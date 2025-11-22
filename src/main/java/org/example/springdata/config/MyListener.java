package org.example.springdata.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpServlet;

/**
 * @Author：方德松
 * @Package：org.example.springdata.config
 * @Project：Springdata
 * @name：Mylistener
 * @Date：2024/12/14 20:05
 * @Filename：Mylistener
 */
@WebListener
public class MyListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent servletContextEvent) {}
    public void contextDestroyed(ServletContextEvent servletContextEvent) {

    }

}
