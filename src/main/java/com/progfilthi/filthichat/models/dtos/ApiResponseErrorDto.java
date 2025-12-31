package com.progfilthi.filthichat.models.dtos;

import java.time.LocalDateTime;

public record ApiResponseErrorDto(
        String message,
        int status,
        String path,
        LocalDateTime timestamp
) {
}
