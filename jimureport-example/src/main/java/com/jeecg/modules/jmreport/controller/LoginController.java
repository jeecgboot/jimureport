package com.jeecg.modules.jmreport.controller;

import cn.dev33.satoken.stp.StpUtil;
import com.jeecg.modules.jmreport.satoken.config.SecurityConfig;
import com.jeecg.modules.jmreport.satoken.util.AjaxRequestUtils;
import org.apache.commons.lang3.StringUtils;
import org.jeecg.modules.jmreport.common.util.JimuI18nUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * 积木报表-设置默认首页跳转
 */
@Controller
public class LoginController {
    private Logger logger = LoggerFactory.getLogger(LoginController.class);
    public final static String LOGIN_PAGE = "/login/login.html";

    @Autowired
    SecurityConfig securityConfig;

    /**
     * 登录请求
     *
     * @param username
     * @param password
     * @param req
     * @return
     */
    @GetMapping("/doLogin")
    public String login(@RequestParam String username, 
                        @RequestParam String password,
                        @RequestParam(required = false) String redirect,
                        jakarta.servlet.http.HttpServletRequest req) {
        logger.info("登录请求，用户名：{}", username);
        // 此处通过yml配置文件获取登录账号和密码，实际项目中请从数据库读取进行验证
        if (securityConfig.getUser().getName().equals(username) && securityConfig.getUser().getPassword().equals(password)) {
            StpUtil.login(securityConfig.getUser().getName());
            logger.info("登录成功，用户名：{}", username);

            // 设置登录来源，方便退出登录时区分
            AjaxRequestUtils.setLoginSessionInfo();
            // 如果存在合法回跳地址，则登录成功后跳转回原始页面（只允许站内路径，排除 //host、/\\host，避免 token 带到外站）
            if (StringUtils.isNotBlank(redirect) && redirect.startsWith("/") && !redirect.startsWith("//") && !redirect.contains("\\")) {
                //update-begin---author:scott ---date:20261117  for：登录后回跳设计页一直提示token失效——前端优先用URL上的token，否则取localStorage里的旧token，回跳时带上新token------------
                String token = URLEncoder.encode(StpUtil.getTokenValue(), StandardCharsets.UTF_8);
                return "redirect:" + redirect + (redirect.contains("?") ? "&" : "?") + "token=" + token;
                //update-end---author:scott ---date:20261117  for：登录后回跳设计页一直提示token失效，回跳时带上新token------------
            }
            return "jmreport/list";
        }else{
            logger.error("登录失败，用户名或密码错误");
            // 返回密码错误提示，需进行URL编码
            StringBuilder redirectUrl = new StringBuilder(LOGIN_PAGE + "?error=1");
            if (StringUtils.isNotBlank(redirect)) {
                redirectUrl.append("&redirect=").append(URLEncoder.encode(redirect, StandardCharsets.UTF_8));
            }
            return "redirect:" + redirectUrl;
        }
    }


    /**
     * 首页跳转
     *
     * @param model
     * @return
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("name", "jimureport");
        return "jmreport/list"; // 视图重定向 - 跳转
    }

    /**
     * 查询登录状态
     *
     * @return
     */
    @RequestMapping("/isLogin")
    public String isLogin() {
        logger.info("查询登录状态:{}", StpUtil.isLogin());
        return "当前会话是否登录：" + StpUtil.isLogin();
    }

    /**
     * 退出登录
     *
     * @return
     */
    @RequestMapping("/logout")
    public String logout() {
        StpUtil.logout();
        return "redirect:" + LOGIN_PAGE;
    }

    /**
     * 口令是否为本次启动随机生成（未配置或仍为默认口令 123456 时），登录页据此提示查看启动日志
     */
    @GetMapping("/isDefaultCredentials")
    @ResponseBody
    public boolean isDefaultCredentials() {
        return securityConfig.isGeneratedPassword();
    }

    /**
     * 登录页多语言配置：是否开启、默认语言、可选语言（与 jeecg.jmreport.i18n 配置一致），未开启时登录页一律显示中文、不显示语言切换
     *
     * @return {"enable":true,"defaultLang":"zh-CN","langs":[{"value":"zh-CN","label":"简体中文"}]}
     * @author wangshuai
     * @since 2026-11-16 【LHZP-2831】积木报表整体国际化
     */
    @GetMapping("/loginLangs")
    @ResponseBody
    public Map<String, Object> loginLangs() {
        Map<String, Object> result = new HashMap<>(4);
        boolean enable = JimuI18nUtils.isEnabled();
        result.put("enable", enable);
        result.put("defaultLang", enable ? JimuI18nUtils.getDefaultLang() : "zh-CN");
        result.put("langs", enable ? JimuI18nUtils.getLangs() : new ArrayList<>());
        return result;
    }
}