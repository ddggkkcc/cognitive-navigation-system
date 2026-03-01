package com.cogninav.api.domain.card;

import com.cogninav.api.domain.user.User;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 认知卡片实体类
 * 代表系统中的问题、答案、概念等认知单元
 */
@Entity
@Table(name = "cognitive_cards", indexes = {
    @Index(name = "idx_cards_user", columnList = "user_id"),
    @Index(name = "idx_cards_topic", columnList = "topic"),
    @Index(name = "idx_cards_type", columnList = "card_type"),
    @Index(name = "idx_cards_created", columnList = "created_at DESC")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CognitiveCard {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(name = "card_type", nullable = false, length = 20)
    private CardType cardType;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 100)
    private String topic;

    @Enumerated(EnumType.STRING)
    @Column(name = "authority_level", length = 20)
    private AuthorityLevel authorityLevel = AuthorityLevel.NORMAL;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "experience_context", columnDefinition = "jsonb")
    private String experienceContext = "{}";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private List<String> tags = new ArrayList<>();

    @Column(name = "difficulty_level")
    private Integer difficultyLevel;

    @Column(name = "is_public")
    private Boolean isPublic = true;

    @Column(name = "view_count")
    private Integer viewCount = 0;

    @Column(name = "like_count")
    private Integer likeCount = 0;

    @Column(name = "save_count")
    private Integer saveCount = 0;

    @Column(name = "branch_count")
    private Integer branchCount = 0;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private String metadata = "{}";

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // 关系映射
    @OneToMany(mappedBy = "sourceCard", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<CardRelationship> outgoingRelationships = new ArrayList<>();

    @OneToMany(mappedBy = "targetCard", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<CardRelationship> incomingRelationships = new ArrayList<>();

    // 业务方法
    public void incrementViewCount() {
        this.viewCount++;
    }

    public void incrementLikeCount() {
        this.likeCount++;
    }

    public void incrementSaveCount() {
        this.saveCount++;
    }

    public void incrementBranchCount() {
        this.branchCount++;
    }

    public void addTag(String tag) {
        if (!this.tags.contains(tag)) {
            this.tags.add(tag);
        }
    }

    public void removeTag(String tag) {
        this.tags.remove(tag);
    }

    public boolean isQuestion() {
        return CardType.QUESTION.equals(this.cardType);
    }

    public boolean isAnswer() {
        return CardType.ANSWER.equals(this.cardType);
    }

    public boolean isConcept() {
        return CardType.CONCEPT.equals(this.cardType);
    }

    public boolean isExample() {
        return CardType.EXAMPLE.equals(this.cardType);
    }

    // 枚举类型
    public enum CardType {
        QUESTION, ANSWER, CONCEPT, EXAMPLE
    }

    public enum AuthorityLevel {
        BEGINNER, NORMAL, EXPERT, MASTER
    }
}