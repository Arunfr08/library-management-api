package com.example.library.service;
import com.example.library.entity.Book;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.repository.BookRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll(getSort("title", "asc"));
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with Id : " + id));
    }

    public Book updateBook(Long id, Book updatedBook) {
        
        Book existingBook = getBookById(id);

        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAvailable(updatedBook.isAvailable());

        return bookRepository.save(existingBook);

    }

    public void deleteBook(Long id) {
        Book existingBook = getBookById(id);
        bookRepository.delete(existingBook);
    }

    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    public List<Book> getBookByTitleContaining(String title) {
        return bookRepository.findByTitleContaining(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.searchByAuthor(author);
    }

    public List<Book> findAvailableBooksByAuthor(String author) {
        return bookRepository.findAvailableBooksByAuthor(author);
    }

    public List<Book> getAllBookSorted(String sortBy, String direction) {
        Sort sort = getSort(sortBy, direction);
        return bookRepository.findAll(sort);
    }

    public Page<Book> getAllBooksPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return bookRepository.findAll(pageable);
    }

    public Page<Book> getAllBooksPaginatedAndSorted(int page, int size, String sortBy, String direction) {
        Sort sort = getSort(sortBy, direction);
        Pageable pageable = PageRequest.of(page, size, sort);
        return bookRepository.findAll(pageable);
    }

    private Sort getSort(String sortBy, String direction) {
        if (direction.equalsIgnoreCase("desc")) {
            return Sort.by(sortBy).descending();
        }
        return Sort.by(sortBy).ascending();
    }

}
