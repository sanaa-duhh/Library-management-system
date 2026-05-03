package com.bits.library;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.repository.AuthorRepository;
import com.bits.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataSeeder(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return; // Avoid re-seeding on restart

        // 10 Authors
        Author rowling    = authorRepository.save(new Author("J.K. Rowling",           "jk.rowling@email.com",      "British",    1965));
        Author orwell     = authorRepository.save(new Author("George Orwell",           "george.orwell@email.com",   "British",    1903));
        Author fitzgerald = authorRepository.save(new Author("F. Scott Fitzgerald",     "f.fitzgerald@email.com",    "American",   1896));
        Author lee        = authorRepository.save(new Author("Harper Lee",              "harper.lee@email.com",      "American",   1926));
        Author marquez    = authorRepository.save(new Author("Gabriel García Márquez",  "garcia.marquez@email.com",  "Colombian",  1927));
        Author tolstoy    = authorRepository.save(new Author("Leo Tolstoy",             "leo.tolstoy@email.com",     "Russian",    1828));
        Author austen     = authorRepository.save(new Author("Jane Austen",             "jane.austen@email.com",     "British",    1775));
        Author hemingway  = authorRepository.save(new Author("Ernest Hemingway",        "e.hemingway@email.com",     "American",   1899));
        Author twain      = authorRepository.save(new Author("Mark Twain",              "mark.twain@email.com",      "American",   1835));
        Author christie   = authorRepository.save(new Author("Agatha Christie",         "agatha.christie@email.com", "British",    1890));

        // 10 Books
        bookRepository.save(new Book("Harry Potter and the Sorcerer's Stone", "Fantasy",          1997, "978-0-439-70818-8", rowling));
        bookRepository.save(new Book("1984",                                  "Dystopian Fiction", 1949, "978-0-451-52493-5", orwell));
        bookRepository.save(new Book("The Great Gatsby",                      "Classic Fiction",   1925, "978-0-7432-7356-5", fitzgerald));
        bookRepository.save(new Book("To Kill a Mockingbird",                 "Literary Fiction",  1960, "978-0-06-112008-4", lee));
        bookRepository.save(new Book("One Hundred Years of Solitude",         "Magical Realism",   1967, "978-0-06-088328-7", marquez));
        bookRepository.save(new Book("War and Peace",                         "Historical Fiction", 1869, "978-1-4000-4469-8", tolstoy));
        bookRepository.save(new Book("Pride and Prejudice",                   "Romance",           1813, "978-0-14-143951-8", austen));
        bookRepository.save(new Book("The Old Man and the Sea",               "Literary Fiction",  1952, "978-0-684-80122-3", hemingway));
        bookRepository.save(new Book("Adventures of Tom Sawyer",              "Adventure",         1876, "978-0-14-243723-0", twain));
        bookRepository.save(new Book("Murder on the Orient Express",          "Mystery",           1934, "978-0-06-207350-2", christie));
    }
}
