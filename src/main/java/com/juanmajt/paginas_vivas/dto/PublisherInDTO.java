package com.juanmajt.paginas_vivas.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PublisherInDTO {
    @NotNull(message = "Name cannot be null")
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotNull(message = "Foundation Date cannot be null")
    private LocalDate foundationDate;
    private Boolean active;

    @Min(1000)
    @Max(52999)
    private Integer postalCode;

    @PositiveOrZero
    private Float ebookRatio;
    private Double latitude;
    private Double longitude;
}
