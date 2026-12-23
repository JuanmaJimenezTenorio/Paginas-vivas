package com.juanmajt.paginas_vivas.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewInDTO {
    @NotNull(message = "Title cannot be null")
    @NotBlank(message = "Title cannot be blank")
    private String title;

    @NotNull(message = "Comment cannot be null")
    @NotBlank(message = "Comment cannot be blank")
    private String comment;
    private Integer readingDays;

    @NotNull
    @Min(0)
    @Max(5)
    private Float rate;
    private Boolean containSpoilers;

    @NotNull(message = "User ID cannot be null")
    private Long userId;
}
