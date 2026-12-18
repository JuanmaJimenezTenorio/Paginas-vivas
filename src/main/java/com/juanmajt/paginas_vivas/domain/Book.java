package com.juanmajt.paginas_vivas.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name= "Book")
@Table(name= "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotNull(message = "Title cannot be null")
    @NotBlank(message = "Title cannot be blank")
    private String title;

    @Column
    @Min(1)
    private Integer pageNumber;

    @Column
    @Positive
    @NotNull(message = "Price cannot be null")
    private Float price;

    @Column
    private LocalDate releaseDate;

    @Column
    private String ISBN;

    @Column
    private Boolean isNew;


    @ManyToOne
    @JoinColumn(name = "author_id")
    @JsonBackReference("author-books")
    private Author author;

    @ManyToMany(mappedBy = "books")
    @JsonBackReference("bookshop-books")
    private List<Bookshop> bookshops;

    @ManyToMany(mappedBy = "purchasedBooksList")
    @JsonBackReference("user-purchased-books")
    private List<User> buyers;

    @OneToMany(mappedBy = "book")
    @JsonManagedReference("book-lines")
    private List<BookingLine> bookingLines = new ArrayList<>();
}
