package com.jeecg.modules.jmreport.controller;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.stp.parameter.SaLoginParameter;
import com.alibaba.fastjson.JSONObject;
import com.jeecg.modules.jmreport.satoken.config.SecurityConfig;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * jeecg CLI 登录：AI skills 用 jeecg auth token 取 token，不用再从浏览器 F12 复制
 * <p>
 * jeecg CLI 在本机起登录页，用户输入账号密码后，CLI 调 /oauth2/token 换 token。三个接口都不用登录（Sa-Token 过滤器不拦截），
 * 账号密码在接口里校验：和 /doLogin 一样读 yml 里配置的账号，实际项目换成查自己的用户表。
 * token 用 Sa-Token 签发（设备类型 cli），和浏览器里的登录互不影响，积木接口直接认
 *
 * @author wangshuai
 * @since 2026-11-09 【LHZP-2457】【敲敲云】skills 对接在线 OAuth 授权
 */
@RestController
@RequestMapping("/oauth2")
public class OAuth2Controller {

    /** 内置的公共客户端 jeecg CLI */
    private static final String CLIENT_ID = "jeecg-cli";
    /** Sa-Token 登录的设备类型，和浏览器登录区分开 */
    private static final String DEVICE_TYPE = "cli";
    /** refresh_token 30 天有效，每刷新一次换一个新的 */
    private static final long REFRESH_EXPIRE_SECONDS = 30 * 24 * 60 * 60;
    /** refresh_token 存在 Sa-Token 的存储里（本示例默认是内存，重启后失效；接入 sa-token-redis 后存 Redis），例如 jimu:cli:refresh:xxx，值是用户名和当前有效的 access_token */
    private static final String REFRESH_KEY = "jimu:cli:refresh:";
    /** 生成 refresh_token 用的安全随机数 */
    private static final SecureRandom RANDOM = new SecureRandom();

    @Autowired
    private SecurityConfig securityConfig;

    /**
     * 授权配置，CLI 执行 jeecg auth login 时先调这个：能请求到说明支持在线授权
     *
     * @param request 当前请求，用来算应用地址，例如 http://127.0.0.1:8085
     * @return 换 token、撤销的地址，支持的换 token 方式，登录要不要验证码
     */
    @GetMapping("/metadata")
    public Map<String, Object> metadata(HttpServletRequest request) {
        String baseUrl = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
        Map<String, Object> metadata = new LinkedHashMap<>();
        metadata.put("issuer", baseUrl);
        metadata.put("token_endpoint", baseUrl + "/oauth2/token");
        metadata.put("revocation_endpoint", baseUrl + "/oauth2/revoke");
        // password：登录页提交账号密码；refresh_token：快过期时续期
        metadata.put("grant_types_supported", List.of("password", "refresh_token"));
        // CLI 装在用户电脑上，是公共客户端，存不住 client_secret
        metadata.put("token_endpoint_auth_methods_supported", List.of("none"));
        // 本示例登录没有验证码，CLI 登录页就不显示验证码
        metadata.put("login_captcha", false);
        return metadata;
    }

    /**
     * 换 token：按 OAuth 标准用表单提交、返回原始 JSON，失败时 HTTP 400
     *
     * @param grantType    password（登录页提交账号密码）或 refresh_token（快过期时续期）
     * @param username     账号，grantType 是 password 时传
     * @param password     密码，grantType 是 password 时传
     * @param clientId     客户端标识，固定是 jeecg-cli
     * @param refreshToken 续期用的 refresh_token，grantType 是 refresh_token 时传
     * @return 成功时是 access_token、refresh_token、expires_in、username；失败时是 error、error_description
     */
    @PostMapping("/token")
    public ResponseEntity<Map<String, Object>> token(@RequestParam(name = "grant_type", required = false) String grantType,
                                                     @RequestParam(name = "username", required = false) String username,
                                                     @RequestParam(name = "password", required = false) String password,
                                                     @RequestParam(name = "client_id", required = false) String clientId,
                                                     @RequestParam(name = "refresh_token", required = false) String refreshToken) {
        Map<String, Object> body;
        if (!CLIENT_ID.equals(clientId)) {
            body = error("invalid_client", "不支持的客户端：" + clientId);
        } else if ("password".equals(grantType)) {
            // 和 /doLogin 一样读 yml 配置的账号密码，实际项目请从数据库读取验证
            boolean ok = securityConfig.getUser().getName().equals(username) && securityConfig.getUser().getPassword().equals(password);
            body = ok ? issueToken(username) : error("invalid_grant", "用户名或密码错误");
        } else if ("refresh_token".equals(grantType)) {
            JSONObject grant = takeOnce(refreshToken);
            String grantUser = grant == null ? null : grant.getString("username");
            if (grantUser == null || !grantUser.equals(securityConfig.getUser().getName())) {
                body = error("invalid_grant", "登录已过期或已被撤销，请重新执行 jeecg auth login");
            } else {
                // 旧的 access_token 一起作废，同一次登录只保留一个有效 token
                StpUtil.logoutByTokenValue(grant.getString("accessToken"));
                body = issueToken(grantUser);
            }
        } else {
            body = error("unsupported_grant_type", "只支持 password 和 refresh_token");
        }
        // token 不能被浏览器或代理缓存（RFC 6749 5.1）
        return (body.containsKey("error") ? ResponseEntity.badRequest() : ResponseEntity.ok())
                .cacheControl(CacheControl.noStore())
                .body(body);
    }

    /**
     * 撤销授权：CLI 执行 jeecg auth logout 时调用，按 RFC 7009 不管 token 是否有效都返回 200
     *
     * @param token CLI 保存的 refresh_token，对应的 access_token 一起作废
     */
    @PostMapping("/revoke")
    public ResponseEntity<Void> revoke(@RequestParam(name = "token", required = false) String token) {
        JSONObject grant = takeOnce(token);
        if (grant != null) {
            StpUtil.logoutByTokenValue(grant.getString("accessToken"));
        }
        return ResponseEntity.ok().build();
    }

    /**
     * 签发 access_token + refresh_token：access_token 是 Sa-Token 的登录 token，不写 Cookie，不影响浏览器里的登录
     */
    private Map<String, Object> issueToken(String username) {
        String accessToken = StpUtil.createLoginSession(username, new SaLoginParameter().setDeviceType(DEVICE_TYPE));
        JSONObject grant = new JSONObject();
        grant.put("username", username);
        grant.put("accessToken", accessToken);
        String refreshToken = randomToken();
        SaManager.getSaTokenDao().set(REFRESH_KEY + refreshToken, grant.toJSONString(), REFRESH_EXPIRE_SECONDS);

        // Sa-Token 配成永久有效（timeout: -1）时按 30 天算，CLI 快过期才续期
        long timeout = StpUtil.getTokenTimeout(accessToken);
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("access_token", accessToken);
        body.put("token_type", "Bearer");
        body.put("expires_in", timeout > 0 ? timeout : REFRESH_EXPIRE_SECONDS);
        body.put("refresh_token", refreshToken);
        body.put("username", username);
        return body;
    }

    /**
     * 取出并删除 refresh_token，一个 refresh_token 只能用一次
     *
     * @return 存的用户名和 access_token；不存在或已过期时返回 null
     */
    private JSONObject takeOnce(String refreshToken) {
        if (StringUtils.isBlank(refreshToken)) {
            return null;
        }
        String value = SaManager.getSaTokenDao().get(REFRESH_KEY + refreshToken);
        if (value == null) {
            return null;
        }
        SaManager.getSaTokenDao().delete(REFRESH_KEY + refreshToken);
        return JSONObject.parseObject(value);
    }

    /**
     * 按 OAuth 标准格式返回错误，例如 {"error":"invalid_grant","error_description":"用户名或密码错误"}，CLI 把 error_description 显示在登录页上
     */
    private static Map<String, Object> error(String error, String description) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", error);
        body.put("error_description", description);
        return body;
    }

    /**
     * 生成 refresh_token：32 字节安全随机数转 Base64URL
     */
    private static String randomToken() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
