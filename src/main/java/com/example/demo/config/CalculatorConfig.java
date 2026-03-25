package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CalculatorConfig {
    @Bean
    public Calculator adder() {
        return (a, b) -> a + b;
    }

    @Bean
    public Calculator subtractor() {
        return (a, b) -> a - b;
    }

    @Bean
    public Calculator multiplier() {
        return (a, b) -> a * b;
    }

    @Bean
    public Calculator division(){
        return (a,b) -> {
            if (b == 0) {
                throw new RuntimeException("Loi chia cho so 0");
            }
            return a/b;
        };
    }
}
