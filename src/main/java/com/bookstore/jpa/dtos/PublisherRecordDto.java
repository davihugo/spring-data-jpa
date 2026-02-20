package com.bookstore.jpa.dtos;

import jakarta.validation.constraints.NotBlank;

public record PublisherRecordDto(
        @NotBlank(message = "Publisher name is required")
        String name) {
}
