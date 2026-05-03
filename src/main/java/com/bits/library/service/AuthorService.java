package com.bits.library.service;

import com.bits.library.entity.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorService {

    List<Author> getAllAuthors();

    Optional<Author> getAuthorById(Long id);

    Author saveAuthor(Author author);

    Author updateAuthor(Long id, Author updatedAuthor);

    void deleteAuthor(Long id);

    List<Author> searchAuthorsByName(String name);

    List<Author> getAuthorsByNationality(String nationality);

    boolean existsByEmail(String email);
}
