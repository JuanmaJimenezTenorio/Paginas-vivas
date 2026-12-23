package com.juanmajt.paginas_vivas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReviewOutDTO {
    private Long id;
    private String title;
    private String comment;
    private LocalDate date;
    private Integer readingDays;
    private Float rate;
    private Boolean containSpoilers;
    private Long bookId;
    private Long userId;
}
