package com.cogninav.api.repository;

import com.cogninav.api.domain.card.CognitiveCard;
import com.cogninav.api.domain.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 认知卡片数据访问接口
 */
@Repository
public interface CognitiveCardRepository extends JpaRepository<CognitiveCard, UUID> {

    Page<CognitiveCard> findByUser(User user, Pageable pageable);
    
    Page<CognitiveCard> findByTopic(String topic, Pageable pageable);
    
    Page<CognitiveCard> findByCategory(String category, Pageable pageable);
    
    Page<CognitiveCard> findByCardType(CognitiveCard.CardType cardType, Pageable pageable);
    
    Page<CognitiveCard> findByIsPublicTrue(Pageable pageable);
    
    List<CognitiveCard> findByUserAndCardType(User user, CognitiveCard.CardType cardType);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND c.cardType = 'QUESTION' ORDER BY c.viewCount DESC")
    List<CognitiveCard> findPopularQuestions(Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND c.cardType = 'ANSWER' ORDER BY c.likeCount DESC")
    List<CognitiveCard> findPopularAnswers(Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND :tag MEMBER OF c.tags")
    Page<CognitiveCard> findByTag(@Param("tag") String tag, Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND LOWER(c.content) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<CognitiveCard> searchByContent(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND (LOWER(c.content) LIKE LOWER(CONCAT('%', :keyword, '%')) OR :keyword MEMBER OF c.tags OR LOWER(c.topic) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<CognitiveCard> fullTextSearch(@Param("keyword") String keyword, Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND c.authorityLevel = 'EXPERT' ORDER BY c.createdAt DESC")
    List<CognitiveCard> findRecentExpertCards(Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.user.isExpert = true AND c.isPublic = true ORDER BY c.createdAt DESC")
    Page<CognitiveCard> findExpertCards(Pageable pageable);
    
    @Query("SELECT DISTINCT c.topic FROM CognitiveCard c WHERE c.isPublic = true")
    List<String> findAllTopics();
    
    @Query("SELECT DISTINCT c.category FROM CognitiveCard c WHERE c.isPublic = true")
    List<String> findAllCategories();
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true AND c.difficultyLevel BETWEEN :minLevel AND :maxLevel")
    Page<CognitiveCard> findByDifficultyRange(@Param("minLevel") Integer minLevel, @Param("maxLevel") Integer maxLevel, Pageable pageable);
    
    @Query("SELECT c FROM CognitiveCard c WHERE c.isPublic = true ORDER BY (c.likeCount * 0.3 + c.viewCount * 0.2 + c.saveCount * 0.5) DESC")
    Page<CognitiveCard> findTrendingCards(Pageable pageable);
    
    @Query("SELECT COUNT(c) FROM CognitiveCard c WHERE c.user = :user")
    long countByUser(@Param("user") User user);
    
    @Query("SELECT COUNT(c) FROM CognitiveCard c WHERE c.user = :user AND c.cardType = :cardType")
    long countByUserAndCardType(@Param("user") User user, @Param("cardType") CognitiveCard.CardType cardType);
}