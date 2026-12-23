package com.juanmajt.paginas_vivas.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name= "User")
@Table(name= "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank(message = "Name cannot be blank")
    @NotNull(message = "Name cannot be null")
    private String fullNameUser;

    @Column
    @NotBlank(message = "Email cannot be blank")
    @NotNull(message = "Email cannot be null")
    @Email
    private String email;

    @Column
    @PositiveOrZero
    private Float booksPerMonth;

    @Column
    private Boolean banned;

    @Column
    private LocalDate birthDateUser;

    @Column
    @PositiveOrZero
    private Integer onPropertyBooks;


    @ManyToMany
    @JoinTable(
            name = "user_property_books",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private List<Book> onPropertyBooksList;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews = new ArrayList<>();
}
