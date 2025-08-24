package org.example.config;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@Configuration
public class EndpointLogger implements InitializingBean {

    @Autowired
    private RequestMappingHandlerMapping handlerMapping;

    @Override
    public void afterPropertiesSet() {
        handlerMapping.getHandlerMethods()
                .forEach((mapping, method) -> System.out.println("Mapped URL: " + mapping));
    }
}
