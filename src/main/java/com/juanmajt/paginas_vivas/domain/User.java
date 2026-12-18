package com.juanmajt.paginas_vivas.domain;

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
    private Float savedMoney;

    @Column
    private Boolean membership;

    @Column
    private LocalDate birthDateUser;

    @Column
    @PositiveOrZero
    @Min(0)
    private Integer purchasedBooks;


    @OneToMany(mappedBy = "user")
    @JsonManagedReference("user-bookings")
    private List<Booking> bookings;

    @ManyToMany
    @JoinTable(
            name = "user_purchased_books",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    @JsonManagedReference("user-purchased-books")
    private List<Book> purchasedBooksList;
}
