package com.logpulse.engine;

import org.springframework.stereotype.Component;

@Component
public class QueryValidator {
    public void validate(String query) {
        if (query != null && (query.contains(";") || query.contains("--"))) {
            throw new IllegalArgumentException("Invalid query syntax: Potential injection detected");
        }
    }
}
