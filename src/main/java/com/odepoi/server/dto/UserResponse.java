package com.odepoi.server.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private String id;
    private String displayName;
    private String avatarUrl;
    private String bio;
}
