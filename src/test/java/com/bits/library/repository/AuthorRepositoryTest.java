package com.bits.library.repository;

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
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = authorRepository.save(
            new Author("Jane Austen", "jane@test.com", "British", 1775));
        author2 = authorRepository.save(
            new Author("Mark Twain", "mark@test.com", "American", 1835));
    }

    @Test
    @DisplayName("findAll returns all saved authors")
    void findAll_returnsAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        assertThat(authors).hasSize(2);
    }

    @Test
    @DisplayName("findById returns the correct author")
    void findById_returnsAuthor() {
        Optional<Author> found = authorRepository.findById(author1.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Jane Austen");
    }

    @Test
    @DisplayName("findByEmail returns author with matching email")
    void findByEmail_returnsAuthor() {
        Optional<Author> found = authorRepository.findByEmail("mark@test.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Mark Twain");
    }

    @Test
    @DisplayName("findByEmail returns empty for non-existent email")
    void findByEmail_returnsEmpty_whenNotFound() {
        Optional<Author> found = authorRepository.findByEmail("nobody@test.com");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("findByNationality returns only matching authors")
    void findByNationality_returnsMatchingAuthors() {
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(1);
        assertThat(british.get(0).getName()).isEqualTo("Jane Austen");
    }

    @Test
    @DisplayName("findByNameContainingIgnoreCase performs case-insensitive search")
    void findByNameContaining_caseInsensitive() {
        List<Author> results = authorRepository.findByNameContainingIgnoreCase("austen");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getName()).isEqualTo("Jane Austen");
    }

    @Test
    @DisplayName("Custom query finds authors with books of a given genre")
    void findAuthorsWithBooksOfGenre_returnsCorrectAuthors() {
        Book book = new Book("Pride and Prejudice", "Romance", 1813, "978-test-001", author1);
        bookRepository.save(book);

        List<Author> authors = authorRepository.findAuthorsWithBooksOfGenre("Romance");
        assertThat(authors).hasSize(1);
        assertThat(authors.get(0).getName()).isEqualTo("Jane Austen");
    }

    @Test
    @DisplayName("save persists a new author correctly")
    void save_persistsAuthor() {
        Author newAuthor = new Author("Leo Tolstoy", "leo@test.com", "Russian", 1828);
        Author saved = authorRepository.save(newAuthor);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Leo Tolstoy");
    }

    @Test
    @DisplayName("delete removes the author from the database")
    void delete_removesAuthor() {
        authorRepository.deleteById(author1.getId());
        assertThat(authorRepository.findById(author1.getId())).isEmpty();
    }
}
