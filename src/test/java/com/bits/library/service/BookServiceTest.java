package com.bits.library.service;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.exception.DuplicateResourceException;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.repository.AuthorRepository;
import com.bits.library.repository.BookRepository;
import com.bits.library.service.impl.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("J.K. Rowling", "jkr@test.com", "British", 1965);
        author.setId(1L);
        book = new Book("Harry Potter", "Fantasy", 1997, "978-001", author);
        book.setId(1L);
    }

    @Test
    @DisplayName("getAllBooks returns list from repository")
    void getAllBooks_returnsAll() {
        when(bookRepository.findAll()).thenReturn(List.of(book));
        List<Book> result = bookService.getAllBooks();
        assertThat(result).hasSize(1);
        verify(bookRepository).findAll();
    }

    @Test
    @DisplayName("getBookById returns book when found")
    void getBookById_returnsBook() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Optional<Book> result = bookService.getBookById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Harry Potter");
    }

    @Test
    @DisplayName("saveBook persists when ISBN is unique and author exists")
    void saveBook_savesWhenValid() {
        when(bookRepository.findByIsbn("978-001")).thenReturn(Optional.empty());
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book saved = bookService.saveBook(book);
        assertThat(saved.getTitle()).isEqualTo("Harry Potter");
        verify(bookRepository).save(book);
    }

    @Test
    @DisplayName("saveBook throws DuplicateResourceException on duplicate ISBN")
    void saveBook_throwsOnDuplicateIsbn() {
        when(bookRepository.findByIsbn("978-001")).thenReturn(Optional.of(book));
        assertThatThrownBy(() -> bookService.saveBook(book))
            .isInstanceOf(DuplicateResourceException.class)
            .hasMessageContaining("978-001");
        verify(bookRepository, never()).save(any());
    }

    @Test
    @DisplayName("saveBook throws ResourceNotFoundException when author not found")
    void saveBook_throwsWhenAuthorNotFound() {
        when(bookRepository.findByIsbn("978-001")).thenReturn(Optional.empty());
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.saveBook(book))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("Author not found");
    }

    @Test
    @DisplayName("updateBook updates fields when book exists")
    void updateBook_updatesFields() {
        Book updated = new Book("Harry Potter Updated", "Fantasy", 1997, "978-001", author);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.findByIsbn("978-001")).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.updateBook(1L, updated);
        assertThat(result.getTitle()).isEqualTo("Harry Potter Updated");
    }

    @Test
    @DisplayName("updateBook throws ResourceNotFoundException when book not found")
    void updateBook_throwsWhenNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.updateBook(99L, book))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("99");
    }

    @Test
    @DisplayName("updateBook throws DuplicateResourceException when ISBN taken by another book")
    void updateBook_throwsOnIsbnTakenByOther() {
        Book other = new Book("Other Book", "Drama", 2000, "978-001", author);
        other.setId(2L);
        Book incoming = new Book("New Title", "Fantasy", 1997, "978-001", author);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookRepository.findByIsbn("978-001")).thenReturn(Optional.of(other));

        assertThatThrownBy(() -> bookService.updateBook(1L, incoming))
            .isInstanceOf(DuplicateResourceException.class);
    }

    @Test
    @DisplayName("getAllBooksWithAuthorDetails returns DTO list from inner join query")
    void getAllBooksWithAuthorDetails_returnsDTO() {
        BookAuthorDTO dto = new BookAuthorDTO(1L, "Harry Potter", "Fantasy",
            1997, "978-001", "J.K. Rowling", "British");
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.getAllBooksWithAuthorDetails();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorName()).isEqualTo("J.K. Rowling");
    }

    @Test
    @DisplayName("deleteBook removes book when it exists")
    void deleteBook_deletesWhenFound() {
        when(bookRepository.existsById(1L)).thenReturn(true);
        bookService.deleteBook(1L);
        verify(bookRepository).deleteById(1L);
    }

    @Test
    @DisplayName("deleteBook throws ResourceNotFoundException when not found")
    void deleteBook_throwsWhenNotFound() {
        when(bookRepository.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> bookService.deleteBook(99L))
            .isInstanceOf(ResourceNotFoundException.class);
    }
}
