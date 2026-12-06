package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public record BookResponse (
        @NotNull
        Long id,

        @NotNull
        String title,

        @NotNull
        String author,

        @NotNull
        Integer publishedYear,

        String isbn
) {
}
