package com.cogninav.api.domain.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 用户实体类
 * 代表认知导航系统的用户
 */
@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_users_email", columnList = "email"),
    @Index(name = "idx_users_username", columnList = "username"),
    @Index(name = "idx_users_expert", columnList = "is_expert")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    @Column(name = "display_name", length = 100)
    private String displayName;

    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "expertise_levels", columnDefinition = "jsonb")
    private String expertiseLevels = "{}";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "learning_preferences", columnDefinition = "jsonb")
    private String learningPreferences = "{}";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "cognitive_profile", columnDefinition = "jsonb")
    private String cognitiveProfile = "{}";

    @Column(name = "is_verified")
    private Boolean isVerified = false;

    @Column(name = "is_expert")
    private Boolean isExpert = false;

    @Column(name = "subscription_tier", length = 20)
    private String subscriptionTier = "free";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    // 业务方法
    public boolean isActive() {
        return lastLoginAt != null && lastLoginAt.isAfter(LocalDateTime.now().minusMonths(1));
    }

    public boolean hasExpertAccess() {
        return isExpert || "premium".equals(subscriptionTier) || "enterprise".equals(subscriptionTier);
    }

    public void updateLastLogin() {
        this.lastLoginAt = LocalDateTime.now();
    }

    // JSON字段的便捷方法
    public void addExpertise(String domain, Integer level) {
        // 这里可以添加JSON操作逻辑
    }

    public Integer getExpertiseLevel(String domain) {
        // 这里可以添加JSON操作逻辑
        return 0;
    }
}