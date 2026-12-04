package com.example.library.repository;
import com.example.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {
    List<Book> findByAuthor(String author);
    List<Book> findByTitle(String title);
    List<Book> findByTitleContaining(String title);
    List<Book> findByTitleIgnoreCase(String title);

    @Query("SELECT b FROM Book b WHERE b.author = :author")
    List<Book> searchByAuthor(@Param("author") String author);

    @Query("SELECT b FROM Book b WHERE b.author = :author AND b.available = true")
    List<Book> findAvailableBooksByAuthor(@Param("author") String author);
}
