package com.indivaragroup.spring_challenge.connections;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnection {

    @PostConstruct
    public void init() {
        System.out.println("Database Connected");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Database Disconnected");
    }
}
