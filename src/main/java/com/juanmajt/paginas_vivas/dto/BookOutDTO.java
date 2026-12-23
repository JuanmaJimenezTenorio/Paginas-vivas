package com.juanmajt.paginas_vivas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookOutDTO {
    private Long id;
    private String title;
    private Integer pageNumber;
    private Float rate;
    private LocalDate releaseDate;
    private String ISBN;
    private Boolean isNew;
    private Long authorId;
    private Long publisherId;
}
