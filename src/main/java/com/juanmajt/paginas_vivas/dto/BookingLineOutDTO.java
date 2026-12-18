package com.juanmajt.paginas_vivas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingLineOutDTO {

    private Long id;
    private Long bookId;
    private Integer quantity;
}