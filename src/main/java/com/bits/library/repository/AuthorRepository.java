package com.bits.library.repository;

import com.bits.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByEmail(String email);

    List<Author> findByNationality(String nationality);

    List<Author> findByNameContainingIgnoreCase(String name);

    // Custom JPQL query – inner join Authors with their Books
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b WHERE b.genre = :genre")
    List<Author> findAuthorsWithBooksOfGenre(@Param("genre") String genre);

    // Custom query – authors who have at least one book published in a given year
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b WHERE b.publishedYear = :year")
    List<Author> findAuthorsWithBooksPublishedInYear(@Param("year") int year);
}
