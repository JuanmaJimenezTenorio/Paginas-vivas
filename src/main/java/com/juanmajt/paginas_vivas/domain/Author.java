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
@Entity(name= "Author")
@Table(name= "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotBlank(message = "Name cannot be blank")
    @NotNull(message = "Name cannot be null")
    private String fullNameAuthor;

    @Column
    @Min(1)
    private Integer bookQuantity;

    @Column
    @Positive
    private Float royalties;

    @Column
    private Boolean alive;

    @Column
    @NotNull(message = "Birthdate cannot be null")
    private LocalDate birthDateAuthor;

    @Column
    private String language;

    @OneToMany(mappedBy = "author")
    @JsonManagedReference("author-books")
    private List<Book> books;
}
