package com.example.library.controller;
import com.example.library.dto.BookRequest;
import com.example.library.dto.BookResponse;
import com.example.library.entity.Book;
import com.example.library.service.BookService;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> getAllBooks() {
        return bookService.getAllBooks().stream().map(BookResponse::from).toList();
    }

    @PostMapping
    public BookResponse addBook(@Valid @RequestBody BookRequest bookRequest) {
        Book book = bookRequest.toEntity();
        Book savedBook = bookService.saveBook(book);
        return BookResponse.from(savedBook);
    }

    @GetMapping("/{id}")
    public BookResponse getBookById(@PathVariable Long id) {
        return BookResponse.from(bookService.getBookById(id));
    }

    @PutMapping("/{id}")
    public BookResponse updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest) {
        Book book = bookRequest.toEntity();
        Book updatedBook = bookService.updateBook(id, book);
        return BookResponse.from(updatedBook);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }

    @GetMapping("/author/{author}")
    public List<BookResponse> getBooksByAuthor(@PathVariable String author) {
        return bookService.getBooksByAuthor(author).stream().map(BookResponse::from).toList();
    }

    @GetMapping("/title/{title}")
    public List<BookResponse> getBooksByTitle(@PathVariable String title) {
        return bookService.getBooksByTitle(title).stream().map(BookResponse::from).toList();
    }

    @GetMapping("/search")
    public List<BookResponse> getBooksByTitleContaining(@RequestParam String title) {
        return bookService.getBookByTitleContaining(title).stream().map(BookResponse::from).toList();
    }

    @GetMapping("/search/author")
    public List<BookResponse> searchByAuthor(@RequestParam String author) {
        return bookService.searchByAuthor(author).stream().map(BookResponse::from).toList();
    }

    @GetMapping("/available/author")
    public List<BookResponse> findAvailableBooksByAuthor(@RequestParam String author) {
        return bookService.findAvailableBooksByAuthor(author).stream().map(BookResponse::from).toList();
    }

    @GetMapping("/sort")
    public List<BookResponse> getBooksSorting(@RequestParam String sortBy, @RequestParam String direction) {
        return bookService.getAllBookSorted(sortBy, direction).stream().map(BookResponse::from).toList();
    }

    @GetMapping("/paginated")
    public Page<BookResponse> getBooksPaginated(@RequestParam int page, @RequestParam int size) {
        return bookService.getAllBooksPaginated(page, size).map(BookResponse::from);
    }
    
    @GetMapping("/paginated-sorted")
    public Page<BookResponse> getAllBooksPaginatedAndSorted(@RequestParam int page, 
        @RequestParam int size, @RequestParam String sortBy, 
        @RequestParam String direction) {
        return bookService.getAllBooksPaginatedAndSorted(page, size, sortBy, direction).map(BookResponse::from);
    }

}
