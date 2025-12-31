package com.perry.tomcat;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.slf4j.bridge.SLF4JBridgeHandler;

import java.io.File;

public class TomcatLauncher {
    static {
        // 关键：将 Tomcat 原生的 JUL 日志桥接到 SLF4J，这样你才能看到 DEBUG 日志
        java.util.logging.LogManager.getLogManager().reset();
        SLF4JBridgeHandler.install();
    }
    public static void main(String[] args) throws LifecycleException {
        // 1. 实例化 Tomcat
        Tomcat tomcat = new Tomcat();

        // 2. 设置基础配置
        tomcat.setPort(8080);
        tomcat.getConnector(); // 触发 Connector 的创建

        // 3. 设置 Web 应用上下文
        // 参数1: contextPath (浏览器访问路径)
        // 参数2: docBase (webapp 文件夹的物理路径)
        String webappPath = new File("src/main/webapp").getAbsolutePath();
        Context context = tomcat.addWebapp("", webappPath);

        // 4. 启动 Tomcat
        System.out.println(">>> 准备触发 Lifecycle.init() 和 start()...");
        tomcat.start();

        System.out.println(">>> Tomcat 已启动，监听端口: 8080");

        // 5. 阻塞主线程，保持服务器运行
        tomcat.getServer().await();
    }
}
