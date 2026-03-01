package com.cogninav.api.domain.card;

import com.cogninav.api.domain.user.User;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 卡片关系实体类
 * 表示认知卡片之间的关系
 */
@Entity
@Table(name = "card_relationships", indexes = {
    @Index(name = "idx_relationships_source", columnList = "source_card_id"),
    @Index(name = "idx_relationships_target", columnList = "target_card_id"),
    @Index(name = "idx_relationships_type", columnList = "relationship_type"),
    @Index(name = "idx_relationships_unique", columnList = "source_card_id, target_card_id, relationship_type", unique = true)
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardRelationship {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_card_id", nullable = false)
    @JsonBackReference
    private CognitiveCard sourceCard;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_card_id", nullable = false)
    @JsonBackReference
    private CognitiveCard targetCard;

    @Enumerated(EnumType.STRING)
    @Column(name = "relationship_type", nullable = false, length = 30)
    private RelationshipType relationshipType;

    @Column(precision = 3, scale = 2)
    private Double weight = 1.0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private String metadata = "{}";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // 业务方法
    public boolean isAnswerRelationship() {
        return RelationshipType.ANSWER_TO.equals(relationshipType);
    }

    public boolean isQuestionRelationship() {
        return RelationshipType.QUESTION_FROM.equals(relationshipType);
    }

    public boolean isBranchRelationship() {
        return RelationshipType.BRANCH_FROM.equals(relationshipType);
    }

    public boolean isRelatedRelationship() {
        return RelationshipType.RELATED_TO.equals(relationshipType);
    }

    public boolean isPrerequisiteRelationship() {
        return RelationshipType.PREREQUISITE.equals(relationshipType);
    }

    // 枚举类型
    public enum RelationshipType {
        ANSWER_TO,          // 答案对应
        QUESTION_FROM,      // 问题来源
        BRANCH_FROM,        // 分支来源
        RELATED_TO,         // 相关关系
        PREREQUISITE,       // 先决条件
        SIMILAR_TO,         // 相似关系
        CONTRAST_WITH,      // 对比关系
        EXAMPLE_OF          // 示例关系
    }

    // 静态工厂方法
    public static CardRelationship createAnswerTo(CognitiveCard source, CognitiveCard target, User user) {
        return CardRelationship.builder()
                .sourceCard(source)
                .targetCard(target)
                .relationshipType(RelationshipType.ANSWER_TO)
                .user(user)
                .weight(1.0)
                .build();
    }

    public static CardRelationship createQuestionFrom(CognitiveCard source, CognitiveCard target, User user) {
        return CardRelationship.builder()
                .sourceCard(source)
                .targetCard(target)
                .relationshipType(RelationshipType.QUESTION_FROM)
                .user(user)
                .weight(1.0)
                .build();
    }

    public static CardRelationship createBranchFrom(CognitiveCard source, CognitiveCard target, User user) {
        return CardRelationship.builder()
                .sourceCard(source)
                .targetCard(target)
                .relationshipType(RelationshipType.BRANCH_FROM)
                .user(user)
                .weight(0.8)
                .build();
    }

    public static CardRelationship createPrerequisite(CognitiveCard source, CognitiveCard target, User user) {
        return CardRelationship.builder()
                .sourceCard(source)
                .targetCard(target)
                .relationshipType(RelationshipType.PREREQUISITE)
                .user(user)
                .weight(0.9)
                .build();
    }
}