package com.example.library.dto;

import com.example.library.entity.Book;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookResponse {

    private Long id;
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public static BookResponse from(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setIsbn(book.getIsbn());
        response.setAvailable(book.isAvailable());
        return response;
    }

}
