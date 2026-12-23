package com.juanmajt.paginas_vivas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UserOutDTO {
    private Long id;
    private String fullNameUser;
    private String email;
    private Float booksPerMonth;
    private Boolean banned;
    private LocalDate birthDateUser;
    private Integer onPropertyBooks;
}
