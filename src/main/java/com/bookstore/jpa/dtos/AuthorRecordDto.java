package com.bookstore.jpa.dtos;

import jakarta.validation.constraints.NotBlank;

public record AuthorRecordDto(
        @NotBlank(message = "Author name is required")
        String name) {
}
