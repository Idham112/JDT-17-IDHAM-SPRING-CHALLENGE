package com.indivaragroup.spring_challenge.service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class MessageService {

    public String getMessage() {
        return "Welcome to Spring";
    }
}
