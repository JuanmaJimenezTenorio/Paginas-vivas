package com.juanmajt.paginas_vivas.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingInDTO {

    @NotNull
    private Long userId;

    @NotNull
    private Long bookshopId;

    @NotEmpty
    @Valid
    private List<BookingLineInDTO> items;

    private String notes;
}
