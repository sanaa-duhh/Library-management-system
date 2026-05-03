package com.bits.library.repository;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    List<Book> findByAuthorId(Long authorId);

    List<Book> findByGenre(String genre);

    List<Book> findByTitleContainingIgnoreCase(String title);

    // Custom JPQL inner join – returns all books with their author details as DTO
    @Query("SELECT new com.bits.library.dto.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishedYear, b.isbn, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    // Custom JPQL inner join – filter by author nationality
    @Query("SELECT new com.bits.library.dto.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishedYear, b.isbn, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a WHERE a.nationality = :nationality")
    List<BookAuthorDTO> findBooksByAuthorNationality(@Param("nationality") String nationality);
}
