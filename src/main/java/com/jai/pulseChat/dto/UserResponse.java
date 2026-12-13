package com.jai.pulseChat.dto;

import java.time.Instant;

public record UserResponse(String id , String username , String email , Instant createdAt) {
}
