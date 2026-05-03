package com.bits.library.service;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {

    List<Book> getAllBooks();

    Optional<Book> getBookById(Long id);

    Book saveBook(Book book);

    Book updateBook(Long id, Book updatedBook);

    void deleteBook(Long id);

    List<Book> getBooksByAuthorId(Long authorId);

    List<Book> getBooksByGenre(String genre);

    List<BookAuthorDTO> getAllBooksWithAuthorDetails();

    boolean existsByIsbn(String isbn);
}
