package com.juanmajt.paginas_vivas.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "BookingLine")
@Table(name = "booking_lines")
public class BookingLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotNull
    @Min(1)
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    @JsonBackReference("booking-lines")
    private Booking booking;

    @ManyToOne
    @JoinColumn(name = "book_id")
    @JsonBackReference("book-lines")
    private Book book;
}
