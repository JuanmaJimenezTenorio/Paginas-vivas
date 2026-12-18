package com.juanmajt.paginas_vivas.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name= "Booking")
@Table(name= "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank(message = "Code cannot be blank")
    @NotNull(message = "Code cannot be null")
    private String code;

    @Column
    @Min(1)
    private Integer quantity;

    @Column
    @NotNull(message = "Total Price cannot be null")
    @Positive
    private Float totalAmount;

    @Column
    private Boolean pickup;

    @Column
    private LocalDate registeredDate;

    @Column
    private String notes;


    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference("user-bookings")
    private User user;

    @ManyToOne
    @JoinColumn(name = "bookshop_id")
    @JsonBackReference("bookshop-bookings")
    private Bookshop bookshop;

    @ManyToMany
    @JoinTable(
            name = "booking_books",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    @JsonManagedReference("booking-books")
    private List<Book> books;
}
