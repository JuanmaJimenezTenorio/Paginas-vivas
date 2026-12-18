package com.juanmajt.paginas_vivas.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name= "Bookshop")
@Table(name= "bookshops")
public class Bookshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotNull(message = "Name cannot be null")
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Column
    @Min(1000)
    @Max(52999)
    private Integer postalCode;

    @Column
    @NotNull(message = "Address cannot be null")
    @NotBlank(message = "Address cannot be blank")
    private String address;

    @Column
    private Float surface;

    @Column
    private LocalDate openingDate;

    @Column
    private Boolean openHolidays;

    @Column
    private Double latitude;

    @Column
    private Double longitude;


    @ManyToMany
    @JoinTable(
            name = "bookshop_books",
            joinColumns = @JoinColumn(name = "bookshop_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    @JsonManagedReference("bookshop-books")
    private List<Book> books;

    @OneToMany(mappedBy = "bookshop")
    @JsonManagedReference("bookshop-bookings")
    private List<Booking> bookings;
}
