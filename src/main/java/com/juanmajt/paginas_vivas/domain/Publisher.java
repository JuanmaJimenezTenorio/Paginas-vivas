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
@Entity(name= "Publisher")
@Table(name= "publishers")
public class Publisher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NotNull(message = "Name cannot be null")
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Column
    @NotNull(message = "Foundation Date cannot be null")
    private LocalDate foundationDate;

    @Column
    private Boolean active;

    @Column
    @Min(1000)
    @Max(52999)
    private Integer postalCode;

    @Column
    @PositiveOrZero
    private Float ebookRatio;

    @Column
    private Double latitude;

    @Column
    private Double longitude;


    @OneToMany(mappedBy = "publisher")
    private List<Book> books = new ArrayList<>();
}
