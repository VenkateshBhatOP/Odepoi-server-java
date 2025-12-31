package com.odepoi.server.controller;

import com.odepoi.server.dto.UserResponse;
import com.odepoi.server.model.User;
import com.odepoi.server.repository.UserRepository;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*") // Allow all for dev
public class UserController {

    private final UserRepository userRepository;
    private final MongoTemplate mongoTemplate;

    public UserController(UserRepository userRepository, MongoTemplate mongoTemplate) {
        this.userRepository = userRepository;
        this.mongoTemplate = mongoTemplate;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable String id) {
        return userRepository.findByProviderId(id)
                .map(this::mapToResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .displayName(user.getUsername()) // Mapping username to displayName
                .avatarUrl(user.getAvatarUrl())
                .bio(user.getBio())
                .build();
    }
}
