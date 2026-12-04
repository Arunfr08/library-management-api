package com.example.library.dto;

import com.example.library.entity.Book;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequest {

    @NotBlank(message = "Title cannot be empty!")
    private String title;

    @NotBlank(message = "Author name cannot be empty!")
    private String author;

    @NotBlank(message = "Isbn cannot be empty!")
    private String isbn;

    public Book toEntity() {
        Book book = new Book();
        book.setTitle(this.title);
        book.setAuthor(this.author);
        book.setIsbn(this.isbn);
        return book;
    }

}
