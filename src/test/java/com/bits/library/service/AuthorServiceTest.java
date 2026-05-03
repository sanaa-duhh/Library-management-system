package com.bits.library.service;

import com.bits.library.entity.Author;
import com.bits.library.exception.DuplicateResourceException;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.repository.AuthorRepository;
import com.bits.library.service.impl.AuthorServiceImpl;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("Jane Austen", "jane@test.com", "British", 1775);
        author.setId(1L);
    }

    @Test
    @DisplayName("getAllAuthors returns list from repository")
    void getAllAuthors_returnsAll() {
        when(authorRepository.findAll()).thenReturn(List.of(author));
        List<Author> result = authorService.getAllAuthors();
        assertThat(result).hasSize(1);
        verify(authorRepository).findAll();
    }

    @Test
    @DisplayName("getAuthorById returns author when found")
    void getAuthorById_returnsAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        Optional<Author> result = authorService.getAuthorById(1L);
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Jane Austen");
    }

    @Test
    @DisplayName("saveAuthor persists when email is unique")
    void saveAuthor_savesWhenEmailUnique() {
        when(authorRepository.findByEmail("jane@test.com")).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author saved = authorService.saveAuthor(author);
        assertThat(saved.getName()).isEqualTo("Jane Austen");
        verify(authorRepository).save(author);
    }

    @Test
    @DisplayName("saveAuthor throws DuplicateResourceException on duplicate email")
    void saveAuthor_throwsOnDuplicateEmail() {
        when(authorRepository.findByEmail("jane@test.com")).thenReturn(Optional.of(author));
        assertThatThrownBy(() -> authorService.saveAuthor(author))
            .isInstanceOf(DuplicateResourceException.class)
            .hasMessageContaining("jane@test.com");
        verify(authorRepository, never()).save(any());
    }

    @Test
    @DisplayName("updateAuthor updates fields when author exists")
    void updateAuthor_updatesFields() {
        Author updated = new Author("Jane A. Smith", "jane@test.com", "British", 1775);
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.findByEmail("jane@test.com")).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.updateAuthor(1L, updated);
        assertThat(result.getName()).isEqualTo("Jane A. Smith");
    }

    @Test
    @DisplayName("updateAuthor throws ResourceNotFoundException when author not found")
    void updateAuthor_throwsWhenNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> authorService.updateAuthor(99L, author))
            .isInstanceOf(ResourceNotFoundException.class)
            .hasMessageContaining("99");
    }

    @Test
    @DisplayName("updateAuthor throws DuplicateResourceException when email taken by another")
    void updateAuthor_throwsOnEmailTakenByOther() {
        Author other = new Author("Other", "jane@test.com", "American", 1900);
        other.setId(2L);
        Author incoming = new Author("Jane Austen", "jane@test.com", "British", 1775);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.findByEmail("jane@test.com")).thenReturn(Optional.of(other));

        assertThatThrownBy(() -> authorService.updateAuthor(1L, incoming))
            .isInstanceOf(DuplicateResourceException.class);
    }

    @Test
    @DisplayName("deleteAuthor deletes when author exists")
    void deleteAuthor_deletesWhenFound() {
        when(authorRepository.existsById(1L)).thenReturn(true);
        authorService.deleteAuthor(1L);
        verify(authorRepository).deleteById(1L);
    }

    @Test
    @DisplayName("deleteAuthor throws ResourceNotFoundException when not found")
    void deleteAuthor_throwsWhenNotFound() {
        when(authorRepository.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> authorService.deleteAuthor(99L))
            .isInstanceOf(ResourceNotFoundException.class);
        verify(authorRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("existsByEmail returns true when email exists")
    void existsByEmail_returnsTrue() {
        when(authorRepository.findByEmail("jane@test.com")).thenReturn(Optional.of(author));
        assertThat(authorService.existsByEmail("jane@test.com")).isTrue();
    }
}
