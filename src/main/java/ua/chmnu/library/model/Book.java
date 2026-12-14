package ua.chmnu.library.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record Book(
        Long id,
        @NotBlank String title,
        @NotBlank String author,
        @Min(1450) @Max(2100) int year,
        boolean available) {

    public Book withId(Long newId) {
        return new Book(newId, title, author, year, available);
    }

    public Book withAvailable(boolean value) {
        return new Book(id, title, author, year, value);
    }
}
