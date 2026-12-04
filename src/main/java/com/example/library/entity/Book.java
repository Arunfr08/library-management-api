package com.example.library.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be empty!")
    private String title;

    @NotBlank(message = "Author name cannot be empty!")
    private String author;

    @NotBlank(message = "Isbn cannot be empty!")
    private String isbn;

    private boolean available = true;

    @JsonManagedReference("book-loans")
    @OneToMany(mappedBy = "book")
    private List<Loan> loans;

}
