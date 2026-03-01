package com.cogninav.api.dto.user;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 用户数据传输对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "用户信息")
public class UserDTO {

    @Schema(description = "用户ID", example = "123e4567-e89b-12d3-a456-426614174000")
    private String id;

    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 50, message = "用户名长度必须在3-50个字符之间")
    @Schema(description = "用户名", example = "expert_zhang")
    private String username;

    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    @Schema(description = "邮箱", example = "expert.zhang@cogninav.com")
    private String email;

    @Size(min = 6, max = 100, message = "密码长度必须在6-100个字符之间")
    @Schema(description = "密码", example = "password123")
    private String password;

    @Schema(description = "显示名称", example = "张架构师")
    private String displayName;

    @Schema(description = "头像URL", example = "https://example.com/avatar.jpg")
    private String avatarUrl;

    @Schema(description = "个人简介", example = "10年微服务架构经验，专注于分布式系统设计")
    private String bio;

    @Schema(description = "专业领域熟练度", example = "{\"微服务\": 8, \"分布式系统\": 9}")
    private Map<String, Integer> expertiseLevels;

    @Schema(description = "学习偏好", example = "{\"preferredMode\": \"visual\", \"dailyGoal\": 30}")
    private Map<String, Object> learningPreferences;

    @Schema(description = "认知特征", example = "{\"learningStyle\": \"conceptual\", \"attentionSpan\": 45}")
    private Map<String, Object> cognitiveProfile;

    @Schema(description = "是否已验证", example = "true")
    private Boolean isVerified;

    @Schema(description = "是否为专家", example = "true")
    private Boolean isExpert;

    @Schema(description = "订阅等级", example = "premium")
    private String subscriptionTier;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "最后登录时间")
    private LocalDateTime lastLoginAt;

    @Schema(description = "卡片数量统计")
    private CardStats cardStats;

    @Schema(description = "学习进度统计")
    private LearningStats learningStats;

    // 嵌套类：卡片统计
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CardStats {
        @Schema(description = "问题卡片数量", example = "25")
        private Long questionCount;
        
        @Schema(description = "答案卡片数量", example = "50")
        private Long answerCount;
        
        @Schema(description = "概念卡片数量", example = "30")
        private Long conceptCount;
        
        @Schema(description = "示例卡片数量", example = "15")
        private Long exampleCount;
        
        @Schema(description = "总卡片数量", example = "120")
        private Long totalCount;
    }

    // 嵌套类：学习进度统计
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LearningStats {
        @Schema(description = "已完成学习路径", example = "5")
        private Long completedPaths;
        
        @Schema(description = "进行中学习路径", example = "3")
        private Long activePaths;
        
        @Schema(description = "总学习时长(分钟)", example = "1250")
        private Long totalLearningMinutes;
        
        @Schema(description = "平均学习效率", example = "85.5")
        private Double averageEfficiency;
    }
}