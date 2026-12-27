package com.Online.demo.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ConfigurationAll extends CorsRegistry {

    public void addCorsMapping(CorsRegistry registry){
        registry.addMapping("/")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("Get","Post","Put", "Delete");}
    }


