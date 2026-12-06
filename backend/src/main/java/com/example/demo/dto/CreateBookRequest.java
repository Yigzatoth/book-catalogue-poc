package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateBookRequest (
        @NotBlank
        @Size(min = 2, max = 100)
        String title,

        @NotBlank
        String author,

        @NotNull
        Integer publishedYear,

        String isbn
) {

}
