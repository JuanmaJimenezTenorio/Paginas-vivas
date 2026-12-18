package com.juanmajt.paginas_vivas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingOutDTO {

    private Long id;
    private String code;
    private Integer quantity;
    private Float totalAmount;
    private Boolean pickup;
    private LocalDate registeredDate;
    private String notes;
    private Long userId;
    private Long bookshopId;
    private List<BookingLineOutDTO> lines;
}
