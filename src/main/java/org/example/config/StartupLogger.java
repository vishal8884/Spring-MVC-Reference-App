package org.example.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebListener;

@WebListener
public class StartupLogger implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Web application starting...");

        // Check DispatcherServlet attribute
        Object dispatcher = null;
        try {
            dispatcher = sce.getServletContext().getServlet("dispatcher");
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }
        if (dispatcher != null) {
            System.out.println("DispatcherServlet is registered: " + dispatcher);
        } else {
            System.out.println("DispatcherServlet NOT found!");
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Web application stopping...");
    }
}
