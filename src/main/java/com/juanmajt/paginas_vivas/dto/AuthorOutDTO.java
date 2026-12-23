package com.juanmajt.paginas_vivas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorOutDTO {
    private Long id;
    private String fullNameAuthor;
    private Integer bookQuantity;
    private Float pagesPerBook;
    private Boolean alive;
    private LocalDate birthDateAuthor;
    private String language;
}
