package com.progfilthi.filthichat.models.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDto(
        UUID userId,
        String username,
        String email,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
