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
 * 简单控制器
 * 不需要数据库连接的测试接口
 */
@RestController
@RequestMapping("/api")
@Tag(name = "简单接口", description = "不需要数据库连接的测试接口")
public class SimpleController {

    @Operation(summary = "系统状态", description = "检查系统是否正常运行")
    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "RUNNING");
        response.put("service", "Cognitive Navigation System");
        response.put("version", "1.0.0-SNAPSHOT");
        response.put("timestamp", LocalDateTime.now());
        response.put("message", "认知导航系统后端服务已启动");
        response.put("coreIdea", "一个人很难问出认知以外的问题");
        response.put("features", new String[] {
            "认知缺口发现",
            "智能追问系统",
            "卡片式学习",
            "专家经验共享"
        });
        return response;
    }

    @Operation(summary = "项目信息", description = "获取项目详细信息")
    @GetMapping("/project")
    public Map<String, Object> projectInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "Cognitive Navigation System (CogniNav)");
        info.put("description", "帮助用户发现认知盲点、突破思维边界的智能导航系统");
        info.put("vision", "让每个人都能发现自己的认知边界并突破它");
        info.put("status", "开发中 (MVP阶段)");
        info.put("startDate", "2026-03-01");
        info.put("techStack", new HashMap<String, String>() {{
            put("backend", "Spring Boot 3.2.5 + Java 17");
            put("database", "PostgreSQL 16 + Redis + Neo4j");
            put("frontend", "React 18 + TypeScript");
            put("ai", "OpenAI API + 本地LLM");
        }});
        info.put("milestones", new String[] {
            "✅ 项目规划与设计",
            "✅ 技术选型与环境搭建", 
            "🔄 后端API开发",
            "⏳ 前端界面开发",
            "⏳ AI集成",
            "⏳ 测试与部署"
        });
        return info;
    }

    @Operation(summary = "欢迎信息", description = "系统欢迎信息")
    @GetMapping("/welcome")
    public String welcome() {
        return """
               🌟 欢迎来到认知导航系统 (CogniNav) 🌟
               
               🎯 我们的使命:
               帮助您发现认知盲点，突破思维边界
               
               💡 核心理念:
               "一个人很难问出认知以外的问题"
               
               🚀 当前进展:
               • 项目架构设计完成
               • 技术环境搭建完成
               • 后端API开发中
               • 前端界面规划中
               
               🔗 可用接口:
               • GET /api/status - 系统状态
               • GET /api/project - 项目信息
               • GET /api/welcome - 欢迎信息
               
               📅 项目启动时间: 2026-03-01
               👨‍💻 开发者: 轩 (Daniel Zheng)
               🤖 助手: 十五 (Fifteen)
               
               让我们一起探索未知的认知领域！
               """;
    }

    @Operation(summary = "健康检查", description = "简单的健康检查接口")
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "healthy");
        health.put("timestamp", LocalDateTime.now().toString());
        health.put("message", "认知导航系统后端服务运行正常");
        return health;
    }

    @Operation(summary = "版本信息", description = "获取系统版本信息")
    @GetMapping("/version")
    public Map<String, Object> version() {
        Map<String, Object> version = new HashMap<>();
        version.put("version", "1.0.0-SNAPSHOT");
        version.put("buildTime", LocalDateTime.now().toString());
        version.put("javaVersion", System.getProperty("java.version"));
        version.put("springBootVersion", "3.2.5");
        version.put("environment", "development");
        return version;
    }
}