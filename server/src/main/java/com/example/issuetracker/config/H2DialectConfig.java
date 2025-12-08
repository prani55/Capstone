package com.example.issuetracker.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import jakarta.annotation.PostConstruct;

@Configuration
@Profile("h2")
public class H2DialectConfig {
    @PostConstruct
    public void init() {
        System.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
    }
}
