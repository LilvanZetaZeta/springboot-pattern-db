package com.example.spring_boot_design_patterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class LowerCaseStrategy implements TextStrategy {
    @Override
    public String apply(String text) {
        return text.toLowerCase();
    }
}