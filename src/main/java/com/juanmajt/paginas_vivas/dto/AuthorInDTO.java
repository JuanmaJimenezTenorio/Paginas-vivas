package com.juanmajt.paginas_vivas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AuthorInDTO {
    @NotBlank(message = "Name cannot be blank")
    @NotNull(message = "Name cannot be null")
    private String fullNameAuthor;
    private Boolean alive;

    @NotNull(message = "Birthdate cannot be null")
    private LocalDate birthDateAuthor;
    private String language;
}
