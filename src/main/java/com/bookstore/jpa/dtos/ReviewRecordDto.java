package com.bookstore.jpa.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ReviewRecordDto(
        @NotBlank(message = "Review comment is required")
        String comment,
        
        @NotNull(message = "Book ID is required")
        UUID bookId) {
}
