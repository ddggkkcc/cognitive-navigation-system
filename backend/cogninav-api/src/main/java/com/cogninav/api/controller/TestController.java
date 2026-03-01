package com.cogninav.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 测试控制器
 * 用于验证应用是否正常运行
 */
@RestController
@RequestMapping("/api/test")
@Tag(name = "测试接口", description = "用于验证系统是否正常运行的测试接口")
public class TestController {

    @Operation(summary = "健康检查", description = "检查应用是否正常运行")
    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now());
        response.put("service", "Cognitive Navigation System API");
        response.put("version", "1.0.0");
        response.put("message", "认知导航系统正常运行中");
        return response;
    }

    @Operation(summary = "系统信息", description = "获取系统基本信息")
    @GetMapping("/info")
    public Map<String, Object> systemInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("project", "Cognitive Navigation System (CogniNav)");
        info.put("coreIdea", "一个人很难问出认知以外的问题");
        info.put("technology", "Spring Boot 3.2.5 + Java 17 + PostgreSQL + React");
        info.put("features", new String[] {
            "认知缺口发现",
            "智能追问系统", 
            "卡片式思维导图",
            "双向学习模式",
            "专家经验共享"
        });
        info.put("status", "开发中");
        info.put("startTime", LocalDateTime.now());
        return info;
    }

    @Operation(summary = "欢迎信息", description = "获取欢迎信息")
    @GetMapping("/welcome")
    public String welcome() {
        return """
               欢迎来到认知导航系统 (CogniNav)!
               
               🎯 项目目标: 帮助用户发现认知盲点，突破思维边界
               💡 核心理念: "一个人很难问出认知以外的问题"
               🚀 当前状态: 开发进行中
               🔗 API文档: http://localhost:8080/swagger-ui.html
               
               让我们一起探索未知的认知领域！
               """;
    }
}