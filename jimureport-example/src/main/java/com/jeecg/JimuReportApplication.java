package com.jeecg;

import com.jeecg.modules.jmreport.satoken.config.SecurityConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

/**
 * 积木报表独立服务启动类
 */
@SpringBootApplication(scanBasePackages = {"org.jeecg", "com.jeecg"})
public class JimuReportApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext application = SpringApplication.run(JimuReportApplication.class, args);
        Environment env = application.getEnvironment();
        String port = env.getProperty("server.port");
        String path = env.containsProperty("server.servlet.context-path")?env.getProperty("server.servlet.context-path"):"";
        String currentEncoding = System.getProperty("file.encoding", "UTF-8");
        if(!currentEncoding.equalsIgnoreCase("UTF-8")){
            // 默认编码不是UTF-8设置为UTF-8
            System.setProperty("file.encoding", "UTF-8");
        }

        // 未配置登录口令时，把本次随机生成的账号口令放进启动完成的提示块，避免淹没在启动日志里
        String loginTip = "";
        SecurityConfig securityConfig = application.getBean(SecurityConfig.class);
        if (securityConfig.isGeneratedPassword()) {
            loginTip = "\n" +
                    "  登录账号   " + securityConfig.getUser().getName() + "\n" +
                    "  登录口令   " + securityConfig.getUser().getPassword() + "\n" +
                    "  （口令每次启动随机生成，可通过环境变量 JIMU_ADMIN_PASSWORD 固定）\n";
        }

        // 标签统一为4个汉字，控制台字体的中英文宽度不成整数比时也能对齐
        String baseUrl = "http://localhost:" + port + path;
        String line = "------------------------------------------------------------\n";
        System.out.println("\n" + line +
                "  JimuReport 积木报表  启动成功\n" +
                "\n" +
                "  报表设计   " + baseUrl + "/jmreport/list\n" +
                "  大屏设计   " + baseUrl + "/drag/list\n" +
                "  智能问数   " + baseUrl + "/jimu/chat2bi/index\n" +
                loginTip +
                line);
    }

}
