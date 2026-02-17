package com.drools.excel;

import com.drools.excel.engine.DroolsRuleEngine;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DroolsExcelApplication {

    public static void main(String[] args) {
        SpringApplication.run(DroolsExcelApplication.class, args);
    }

    @Bean
    public DroolsRuleEngine droolsRuleEngine() {
        return new DroolsRuleEngine();
    }
}
