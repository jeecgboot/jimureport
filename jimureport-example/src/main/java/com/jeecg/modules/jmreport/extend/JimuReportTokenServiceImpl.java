package com.jeecg.modules.jmreport.extend;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.stp.StpUtil;
import com.jeecg.modules.jmreport.satoken.config.SecurityConfig;
import com.jeecg.modules.jmreport.satoken.util.AjaxRequestUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jeecg.modules.jmreport.api.JmReportTokenServiceI;
import org.jeecg.modules.jmreport.common.constant.JmConst;
import org.jeecg.modules.jmreport.common.expetion.JimuReportException;
import org.jeecg.modules.jmreport.common.util.JimuSpringContextUtils;
import org.jeecg.modules.jmreport.common.util.OkConvertUtils;
import org.jeecg.modules.jmreport.common.vo.JmDictModel;
import org.jeecg.modules.jmreport.common.vo.JmRoleModel;
import org.jeecg.modules.jmreport.common.vo.JmSysDictModel;
import org.jeecg.modules.jmreport.common.vo.JmUserModel;
import org.jeecg.modules.jmreport.desreport.model.JmPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 * 自定义积木报表鉴权(如果不进行自定义，则所有请求不做权限控制)
 * 1.自定义获取登录token
 * 2.自定义获取登录用户
 */
@Slf4j
@Component
public class JimuReportTokenServiceImpl implements JmReportTokenServiceI {
    @Autowired
    SecurityConfig securityConfig;
    
    /**
     * 通过请求获取Token
     * @param request
     * @return
     */
    @Override
    public String getToken(HttpServletRequest request) {
        String token = null;
        try {
            token = StpUtil.getTokenValue();
        } catch (Exception e) {
            //log.warn(" SA-TOKEN，获取Token异常: {}", e.getMessage());
        }
        if(StringUtils.isEmpty(token) && request != null){
            token = request.getParameter("token");
            // 将URL上的token设置到SaToken上下文，方便后续操作
            log.info("------SA--Init--TOKEN-----RequestPath={} ，从URL参数获取Token = {}", SaHolder.getRequest().getRequestPath(), token);
            StpUtil.setTokenValue(token);
        }
        return token;
    }

    /**
     * 通过Token获取登录人用户名
     * @param token
     * @return
     */
    @Override
    public String getUsername(String token) {
        String username = StpUtil.getLoginIdAsString();
        log.debug("------SA--TOKEN-----RequestPath={} ，Token={} , LoginId={}", SaHolder.getRequest().getRequestPath(), token, username);
        return username;
    }

    /**
     * 自定义用户拥有的角色
     *
     * @param token
     * @return
     */
    @Override
    public String[] getRoles(String token) {
        //积木内置三个角色 "admin","lowdeveloper","dbadeveloper"
        return new String[]{"admin","lowdeveloper","dbadeveloper","chat2bi"};
    }


    /**
     * 自定义用户拥有的权限指令
     * 
     * @param token
     * @return
     */
    @Override
    public String[] getPermissions(String token) {
        return new String[]{
                // ===== 大屏（仪表盘 BI）按钮权限，与 drag 模块各控制器 @RequiresPermissions 一致 =====
                "drag:datasource:testConnection", // 数据源连接测试
                "drag:datasource:saveOrUpate",    // 数据源新增/编辑
                "drag:datasource:delete",         // 数据源删除
                "drag:datasource:deleteBatch",    // 数据源批量删除
                "drag:datasource:queryById",      // 数据源详情查询
                "drag:dataset:save",              // 数据集保存
                "drag:dataset:delete",            // 数据集删除
                "drag:analysis:sql",              // SQL解析
                "drag:design:getTotalData",       // 仪表盘对Online表单展示数据
                "drag:iconlib:config",            // 图标库配置
                "onl:drag:clear:recovery",        // 清空回收站
                "onl:drag:page:delete",           // 仪表盘页面删除
                "onl:drag:category:delete",       // 仪表盘分类删除
                "onl:drag:comp:add",              // 组件新增
                "onl:drag:comp:edit",             // 组件编辑
                "onl:drag:comp:delete",           // 组件删除
                "onl:drag:comp:deleteBatch",      // 组件批量删除
                "onl:drag:getRawTableData",       // 获取原始表数据
                // ===== 积木报表按钮权限，与 jmreport 各控制器 @RequiresPermissions 一致 =====
                "jmreport:exportJob:plugin",         // 导出任务-插件
                "jmreport:exportJob:list",           // 导出任务-列表
                "jmreport:exportJob:save",           // 导出任务-保存
                "jmreport:exportJob:detail",         // 导出任务-详情
                "jmreport:exportJob:delete",         // 导出任务-删除
                "jmreport:exportJob:status",         // 导出任务-状态变更
                "jmreport:exportJob:run",            // 导出任务-执行
                "jmreport:map:add",                  // 地图-新增
                "jmreport:map:delete",               // 地图-删除
                "jmreport:reportGroup:list",         // 报表分组-列表
                "jmreport:reportGroup:detail",       // 报表分组-详情
                "jmreport:reportGroup:save",         // 报表分组-保存
                "jmreport:reportGroup:delete",       // 报表分组-删除
                "jmreport:category:add",             // 报表分类-新增
                "jmreport:category:edit",            // 报表分类-编辑
                "jmreport:category:delete",          // 报表分类-删除
                "jmreport:category:reduction",       // 报表分类-还原
                "jmreport:category:completelyDelete",// 报表分类-彻底删除
                "jmreport:category:batchMove",       // 报表分类-批量移动
                "jmreport:category:folderSort",      // 报表分类-文件夹排序
                "jmreport:datasource:testConnection",// 数据源连接测试
                "jmreport:datasource:saveOrUpate",   // 数据源新增/编辑
                "jmreport:datasource:delete",        // 数据源删除
                "jmreport:design:loadTableData",     // 设计器-加载表数据
                "jmreport:design:parseField",        // 设计器-解析字段(SQL/API/JavaBean/填报处理器)
                "jmreport:design:loadTable",         // 设计器-库表/字段元数据查询
                "jmreport:design:saveDb",            // 设计器-数据集保存
                "jmreport:design:filesDataset",      // 设计器-文件数据集
                "jmreport:design:editEnhance",       // 设计器-增强代码(JS/CSS/Python)
                "jmreport:datasource:query",          // 数据源-查询(列表/详情)
                "jmreport:design:save",               // 设计器保存
                "jmreport:ai:tableMeta",               // 积木报表 AI数据建模
                "jmreport:i18n:list",                // 报表多语言-查看
                "jmreport:i18n:save",                // 报表多语言-保存
                "jmreport:i18n:delete",              // 报表多语言-删除
        };
    }

    /**
     * 是否为分享/钻取访问：钻取地址带 jmLink 或 previousPage 参数，或已持有该报表的分享凭证Cookie（JM_ST_{报表ID}）
     * 这类请求未登录时不跳登录页，交给后续分享校验处理（校验不通过照常返回无权限）
     * @author scott
     * @since 2026-10-24 独立版从分享页钻取跳登录页
     */
    private boolean isShareDrillRequest(HttpServletRequest request) {
        if (request == null) {
            return false;
        }
        if (StringUtils.isNotEmpty(request.getParameter("jmLink")) || StringUtils.isNotEmpty(request.getParameter("previousPage"))) {
            return true;
        }
        String uri = request.getRequestURI();
        int idx = uri == null ? -1 : uri.indexOf("/jmreport/view/");
        if (idx < 0 || request.getCookies() == null) {
            return false;
        }
        String reportId = uri.substring(idx + "/jmreport/view/".length()).split("/")[0];
        for (Cookie cookie : request.getCookies()) {
            if (("JM_ST_" + reportId).equals(cookie.getName()) && StringUtils.isNotEmpty(cookie.getValue())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Token校验
     * @param token
     * @return
     */
    @Override
    public Boolean verifyToken(String token) {
        try {
            if(securityConfig.getEnable()!=null && !securityConfig.getEnable()){
                // 如果security.enable=false,则不进行登录校验
                return true;
            }
            StpUtil.checkLogin();
            log.debug("--SaToken verifyToken-成功！RequestPath={}，Token = {}", SaHolder.getRequest().getRequestPath(), token);
        } catch (Exception e) {
            log.warn("Token校验失败: token = {}，error:{}", token, e.getMessage());
            
            if(e instanceof NotLoginException){
                // 跳转登录页面
                try {
                    HttpServletRequest request = JimuSpringContextUtils.getHttpServletRequest();
                    //update-begin---author:scott ---date:20261024  for：分享页钻取跳登录页——此处在分享校验之前执行，直接重定向会使后续分享/钻取校验失效；带分享钻取上下文的请求不跳转，是否放行仍由分享校验决定------------
                    if(!AjaxRequestUtils.isAjaxRequest(request) && !isShareDrillRequest(request)){
                    //update-end---author:scott ---date:20261024  for：分享页钻取跳登录页，带分享钻取上下文的请求不跳转------------
                        String redirect = URLEncoder.encode(request.getRequestURI(), StandardCharsets.UTF_8);
                        JimuSpringContextUtils.getHttpServletResponse().sendRedirect("/login/login.html?redirect=" + redirect);
                    }
                } catch (Exception ex) {
                }
                return false;
            }else{
                throw new JimuReportException(e);
            }
        }
        return true;
    }

//    /**
//     *  自定义请求头
//     * @return
//     */
//    @Override
//    public HttpHeaders customApiHeader() {
//        HttpHeaders header = new HttpHeaders();
//        header.add("custom-header1", "Please set a custom value 1");
//        header.add("token", "token value 2");
//        return header;
//    }

    /**
     * 自定义租户
     *
     * @return
     */
    @Override
    public String getTenantId() {
        String headerTenantId = null;
        HttpServletRequest request = JimuSpringContextUtils.getHttpServletRequest();
        if (request != null) {
            headerTenantId = request.getHeader(JmConst.HEADER_TENANT_KEY);
            if(OkConvertUtils.isEmpty(headerTenantId)){
                headerTenantId = request.getHeader(JmConst.HEADER_TENANT_ID);
            }
            if(OkConvertUtils.isEmpty(headerTenantId)){
                headerTenantId = request.getParameter(JmConst.TENANT_ID);
            }
        }
        return headerTenantId;
    }

    /**
     * 【示例】集成方系统字典：编码 -> 字典名称。实际项目换成查自己的字典表（如JeecgBoot的sys_dict）
     */
    private static final Map<String, String> DEMO_DICT_NAMES = new LinkedHashMap<String, String>() {{
        put("sex", "性别");
        put("xueli", "学历");
    }};

    /**
     * 【示例】集成方系统字典：编码 -> 字典项。实际项目换成查自己的字典项表（如JeecgBoot的sys_dict_item）
     */
    private static final Map<String, List<JmDictModel>> DEMO_DICT_ITEMS = new LinkedHashMap<String, List<JmDictModel>>() {{
        put("sex", Arrays.asList(new JmDictModel("1", "男"), new JmDictModel("2", "女")));
        put("xueli", Arrays.asList(new JmDictModel("1", "大专"), new JmDictModel("2", "本科"),
                new JmDictModel("3", "硕士"), new JmDictModel("4", "博士")));
    }};

    /**
     * 根据字典编码查询字典项，在线填报的"数据字典"控件会先取这里，这里没有才用积木自己的字典。
     * 只要按编码返回全部字典项即可，下拉搜索、已选项回显、分页都由积木侧完成
     *
     * @param dictCode 字典编码
     * @return
     */
    @Override
    public List<JmDictModel> getDictItems(String dictCode) {
        return DEMO_DICT_ITEMS.get(dictCode);
    }

    /**
     * 分页查询系统字典列表，供设计器"选择字典"弹窗的【系统字典】页签使用
     *
     * @param token    用户token
     * @param dictName 字典名称（模糊查询，可为空）
     * @param dictCode 字典编码（模糊查询，可为空）
     * @param pageNo   当前页码
     * @param pageSize 每页记录数
     * @return
     */
    @Override
    public JmPage<JmSysDictModel> getDictList(String token, String dictName, String dictCode, Integer pageNo, Integer pageSize) {
        List<JmSysDictModel> allList = new ArrayList<>();
        for (Map.Entry<String, String> dict : DEMO_DICT_NAMES.entrySet()) {
            allList.add(new JmSysDictModel(dict.getKey(), dict.getValue()));
        }
        if (StringUtils.isNotEmpty(dictName)) {
            allList.removeIf(dict -> dict.getDictName() == null || !dict.getDictName().contains(dictName));
        }
        if (StringUtils.isNotEmpty(dictCode)) {
            allList.removeIf(dict -> dict.getDictCode() == null || !dict.getDictCode().contains(dictCode));
        }
        return buildPage(allList, pageNo, pageSize);
    }

    @Override
    public JmPage<JmRoleModel> getRoleList(String token, String keyword, Integer pageNo, Integer pageSize) {
        String[] roleCodes = getRoles(token);
        List<JmRoleModel> allList = new ArrayList<>();
        for (String roleCode : roleCodes) {
            JmRoleModel role = new JmRoleModel();
            role.setRoleCode(roleCode);
            role.setRoleName(roleCode);
            allList.add(role);
        }
        if (StringUtils.isNotEmpty(keyword)) {
            allList.removeIf(role -> (role.getRoleCode() == null || !role.getRoleCode().contains(keyword))
                    && (role.getRoleName() == null || !role.getRoleName().contains(keyword)));
        }
        return buildPage(allList, pageNo, pageSize);
    }

    @Override
    public JmPage<JmUserModel> getUserList(String token, String keyword, Integer pageNo, Integer pageSize) {
        List<JmUserModel> allList = new ArrayList<>();
        try {
            String loginId = StpUtil.getLoginIdAsString();
            JmUserModel user = new JmUserModel();
            user.setUserId(loginId);
            user.setUsername(loginId);
            allList.add(user);
        } catch (Exception e) {
            log.warn("获取当前登录用户失败: {}", e.getMessage());
        }
        if (StringUtils.isNotEmpty(keyword)) {
            allList.removeIf(user -> (user.getUserId() == null || !user.getUserId().contains(keyword))
                    && (user.getUsername() == null || !user.getUsername().contains(keyword)));
        }
        return buildPage(allList, pageNo, pageSize);
    }

    private <T> JmPage<T> buildPage(List<T> list, Integer pageNo, Integer pageSize) {
        int current = (pageNo == null || pageNo < 1) ? 1 : pageNo;
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;
        JmPage<T> page = new JmPage<>();
        page.setPageNo(current);
        page.setPageSize(size);
        page.setTotal(list.size());
        int pages = size > 0 ? (int) Math.ceil((double) list.size() / size) : 1;
        page.setPages(pages);
        int fromIndex = (current - 1) * size;
        int toIndex = Math.min(fromIndex + size, list.size());
        page.setRecords(fromIndex >= list.size() ? new ArrayList<>() : new ArrayList<>(list.subList(fromIndex, toIndex)));
        return page;
    }
}