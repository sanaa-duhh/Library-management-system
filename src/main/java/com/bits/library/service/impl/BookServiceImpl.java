package com.bits.library.service.impl;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.exception.DuplicateResourceException;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.repository.AuthorRepository;
import com.bits.library.repository.BookRepository;
import com.bits.library.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public Book saveBook(Book book) {
        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new DuplicateResourceException(
                "A book with ISBN '" + book.getIsbn() + "' already exists.");
        }
        // Verify the author exists
        Author author = authorRepository.findById(book.getAuthor().getId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Author not found with id: " + book.getAuthor().getId()));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, Book updatedBook) {
        Book existing = bookRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        // Allow ISBN update only if not taken by a different book
        Optional<Book> byIsbn = bookRepository.findByIsbn(updatedBook.getIsbn());
        if (byIsbn.isPresent() && !byIsbn.get().getId().equals(id)) {
            throw new DuplicateResourceException(
                "ISBN '" + updatedBook.getIsbn() + "' is already used by another book.");
        }

        Author author = authorRepository.findById(updatedBook.getAuthor().getId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Author not found with id: " + updatedBook.getAuthor().getId()));

        existing.setTitle(updatedBook.getTitle());
        existing.setGenre(updatedBook.getGenre());
        existing.setPublishedYear(updatedBook.getPublishedYear());
        existing.setIsbn(updatedBook.getIsbn());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthorId(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getAllBooksWithAuthorDetails() {
        return bookRepository.findAllBooksWithAuthorDetails();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn).isPresent();
    }
}
