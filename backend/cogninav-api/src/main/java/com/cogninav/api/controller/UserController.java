package com.cogninav.api.controller;

import com.cogninav.api.domain.user.User;
import com.cogninav.api.dto.user.UserDTO;
import com.cogninav.api.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

/**
 * 用户控制器
 * 处理用户相关的HTTP请求
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "用户管理", description = "用户注册、登录、信息管理等相关接口")
public class UserController {

    private final UserRepository userRepository;

    @Operation(summary = "获取用户列表", description = "分页获取所有用户信息")
    @GetMapping
    public ResponseEntity<Page<User>> getUsers(
            @Parameter(description = "分页参数") Pageable pageable) {
        log.info("获取用户列表，分页参数: {}", pageable);
        Page<User> users = userRepository.findAll(pageable);
        return ResponseEntity.ok(users);
    }

    @Operation(summary = "获取用户详情", description = "根据用户ID获取用户详细信息")
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(
            @Parameter(description = "用户ID", required = true) @PathVariable UUID id) {
        log.info("获取用户详情，用户ID: {}", id);
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "创建用户", description = "创建新用户")
    @PostMapping
    public ResponseEntity<User> createUser(
            @Parameter(description = "用户信息", required = true) 
            @Valid @RequestBody UserDTO userDTO) {
        log.info("创建用户，用户名: {}", userDTO.getUsername());
        
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(userDTO.getUsername())) {
            log.warn("用户名已存在: {}", userDTO.getUsername());
            return ResponseEntity.badRequest().build();
        }
        
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            log.warn("邮箱已存在: {}", userDTO.getEmail());
            return ResponseEntity.badRequest().build();
        }
        
        // 创建用户实体
        User user = User.builder()
                .username(userDTO.getUsername())
                .email(userDTO.getEmail())
                .passwordHash(userDTO.getPassword()) // 实际应用中需要加密
                .displayName(userDTO.getDisplayName())
                .avatarUrl(userDTO.getAvatarUrl())
                .bio(userDTO.getBio())
                .isExpert(userDTO.getIsExpert() != null ? userDTO.getIsExpert() : false)
                .subscriptionTier(userDTO.getSubscriptionTier() != null ? userDTO.getSubscriptionTier() : "free")
                .build();
        
        User savedUser = userRepository.save(user);
        log.info("用户创建成功，用户ID: {}", savedUser.getId());
        return ResponseEntity.ok(savedUser);
    }

    @Operation(summary = "更新用户信息", description = "更新指定用户的信息")
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
            @Parameter(description = "用户ID", required = true) @PathVariable UUID id,
            @Parameter(description = "用户信息", required = true) 
            @Valid @RequestBody UserDTO userDTO) {
        log.info("更新用户信息，用户ID: {}", id);
        
        return userRepository.findById(id)
                .map(existingUser -> {
                    // 更新用户信息
                    if (userDTO.getDisplayName() != null) {
                        existingUser.setDisplayName(userDTO.getDisplayName());
                    }
                    if (userDTO.getAvatarUrl() != null) {
                        existingUser.setAvatarUrl(userDTO.getAvatarUrl());
                    }
                    if (userDTO.getBio() != null) {
                        existingUser.setBio(userDTO.getBio());
                    }
                    if (userDTO.getIsExpert() != null) {
                        existingUser.setIsExpert(userDTO.getIsExpert());
                    }
                    if (userDTO.getSubscriptionTier() != null) {
                        existingUser.setSubscriptionTier(userDTO.getSubscriptionTier());
                    }
                    
                    User updatedUser = userRepository.save(existingUser);
                    log.info("用户信息更新成功，用户ID: {}", updatedUser.getId());
                    return ResponseEntity.ok(updatedUser);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "删除用户", description = "删除指定用户")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "用户ID", required = true) @PathVariable UUID id) {
        log.info("删除用户，用户ID: {}", id);
        
        if (!userRepository.existsById(id)) {
            log.warn("用户不存在，用户ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        userRepository.deleteById(id);
        log.info("用户删除成功，用户ID: {}", id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "搜索用户", description = "根据关键词搜索用户")
    @GetMapping("/search")
    public ResponseEntity<Page<User>> searchUsers(
            @Parameter(description = "搜索关键词", required = true) @RequestParam String keyword,
            @Parameter(description = "分页参数") Pageable pageable) {
        log.info("搜索用户，关键词: {}", keyword);
        
        // 这里简化处理，实际应该使用更复杂的搜索逻辑
        Page<User> users = userRepository.findAll(pageable); // 临时实现
        return ResponseEntity.ok(users);
    }

    @Operation(summary = "获取专家用户", description = "获取所有专家用户")
    @GetMapping("/experts")
    public ResponseEntity<Page<User>> getExperts(
            @Parameter(description = "分页参数") Pageable pageable) {
        log.info("获取专家用户列表");
        
        Page<User> experts = userRepository.findAll(pageable); // 临时实现，需要过滤专家
        return ResponseEntity.ok(experts);
    }

    @Operation(summary = "用户登录", description = "用户登录接口")
    @PostMapping("/login")
    public ResponseEntity<User> login(
            @Parameter(description = "用户名", required = true) @RequestParam String username,
            @Parameter(description = "密码", required = true) @RequestParam String password) {
        log.info("用户登录，用户名: {}", username);
        
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        User user = userOptional.get();
        // 简化密码验证，实际应用中需要加密验证
        if (password.equals(user.getPasswordHash())) { // 临时实现
            user.updateLastLogin();
            User updatedUser = userRepository.save(user);
            log.info("用户登录成功，用户ID: {}", updatedUser.getId());
            return ResponseEntity.ok(updatedUser);
        } else {
            log.warn("密码错误，用户名: {}", username);
            return ResponseEntity.status(401).build();
        }
    }

    @Operation(summary = "用户登出", description = "用户登出接口")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @Parameter(description = "用户ID", required = true) @RequestParam UUID userId) {
        log.info("用户登出，用户ID: {}", userId);
        // 实际应用中可能需要处理会话管理
        return ResponseEntity.ok().build();
    }
}