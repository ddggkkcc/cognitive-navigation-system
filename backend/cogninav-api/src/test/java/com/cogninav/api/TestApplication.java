package com.cogninav.api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TestApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestApplication.class, args);
    }

    @Bean
    public CommandLineRunner testDatabaseConnection() {
        return args -> {
            System.out.println("✅ 认知导航系统测试应用启动成功！");
            System.out.println("🎯 项目名称: Cognitive Navigation System (CogniNav)");
            System.out.println("🚀 技术栈: Spring Boot 3.2.5 + Java 17 + PostgreSQL");
            System.out.println("📅 当前时间: " + java.time.LocalDateTime.now());
            System.out.println("💡 核心理念: 一个人很难问出认知以外的问题");
            System.out.println("🔗 API地址: http://localhost:8080/api");
            System.out.println("📚 Swagger UI: http://localhost:8080/swagger-ui.html");
        };
    }
}