package com.bits.library.repository;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        author = authorRepository.save(
            new Author("J.K. Rowling", "jkr@test.com", "British", 1965));
        book1 = bookRepository.save(
            new Book("Harry Potter", "Fantasy", 1997, "978-001", author));
        book2 = bookRepository.save(
            new Book("Chamber of Secrets", "Fantasy", 1998, "978-002", author));
    }

    @Test
    @DisplayName("findAll returns all saved books")
    void findAll_returnsAllBooks() {
        assertThat(bookRepository.findAll()).hasSize(2);
    }

    @Test
    @DisplayName("findById returns the correct book")
    void findById_returnsBook() {
        Optional<Book> found = bookRepository.findById(book1.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Harry Potter");
    }

    @Test
    @DisplayName("findByIsbn returns book with matching ISBN")
    void findByIsbn_returnsBook() {
        Optional<Book> found = bookRepository.findByIsbn("978-001");
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Harry Potter");
    }

    @Test
    @DisplayName("findByIsbn returns empty for unknown ISBN")
    void findByIsbn_returnsEmpty() {
        assertThat(bookRepository.findByIsbn("999-UNKNOWN")).isEmpty();
    }

    @Test
    @DisplayName("findByAuthorId returns all books for that author")
    void findByAuthorId_returnsBooks() {
        List<Book> books = bookRepository.findByAuthorId(author.getId());
        assertThat(books).hasSize(2);
    }

    @Test
    @DisplayName("findByGenre returns books with matching genre")
    void findByGenre_returnsMatchingBooks() {
        List<Book> books = bookRepository.findByGenre("Fantasy");
        assertThat(books).hasSize(2);
    }

    @Test
    @DisplayName("Custom INNER JOIN query returns DTO with author details")
    void findAllBooksWithAuthorDetails_returnsDTO() {
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthorDetails();
        assertThat(results).hasSize(2);
        assertThat(results.get(0).getAuthorName()).isEqualTo("J.K. Rowling");
        assertThat(results.get(0).getAuthorNationality()).isEqualTo("British");
    }

    @Test
    @DisplayName("Custom query filters books by author nationality")
    void findBooksByAuthorNationality_returnsCorrectBooks() {
        Author american = authorRepository.save(
            new Author("Mark Twain", "mt@test.com", "American", 1835));
        bookRepository.save(new Book("Tom Sawyer", "Adventure", 1876, "978-003", american));

        List<BookAuthorDTO> british = bookRepository.findBooksByAuthorNationality("British");
        assertThat(british).hasSize(2);
        british.forEach(b -> assertThat(b.getAuthorNationality()).isEqualTo("British"));
    }

    @Test
    @DisplayName("save persists book with author relationship")
    void save_persistsBookWithAuthor() {
        Book newBook = new Book("Fantastic Beasts", "Fantasy", 2001, "978-004", author);
        Book saved = bookRepository.save(newBook);
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getAuthor().getName()).isEqualTo("J.K. Rowling");
    }
}
