package com.cogninav.api.repository;

import com.cogninav.api.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 用户数据访问接口
 */
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
    
    List<User> findByIsExpertTrue();
    
    List<User> findBySubscriptionTier(String subscriptionTier);
    
    @Query("SELECT u FROM User u WHERE LOWER(u.displayName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(u.bio) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<User> searchByKeyword(@Param("keyword") String keyword);
    
    @Query("SELECT u FROM User u WHERE u.lastLoginAt IS NOT NULL AND u.lastLoginAt > CURRENT_TIMESTAMP - INTERVAL '30 days'")
    List<User> findActiveUsers();
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.isExpert = true")
    long countExperts();
    
    @Query("SELECT u FROM User u WHERE u.isExpert = true ORDER BY u.createdAt DESC")
    List<User> findRecentExperts();
}