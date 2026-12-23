package com.juanmajt.paginas_vivas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookInDTO {
    @NotNull(message = "Title cannot be null")
    @NotBlank(message = "Title cannot be blank")
    private String title;

    @Min(1)
    private Integer pageNumber;

    @NotNull
    private LocalDate releaseDate;
    private String ISBN;
    private Boolean isNew;

    @NotNull(message = "Author ID cannot be null")
    private Long authorId;

    @NotNull(message = "Publisher ID cannot be null")
    private Long publisherId;
}
