package com.juanmajt.paginas_vivas.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PublisherOutDTO {
    private Long id;
    private String name;
    private LocalDate foundationDate;
    private Boolean active;
    private Integer postalCode;
    private Float ebookRatio;
    private Double latitude;
    private Double longitude;
}
