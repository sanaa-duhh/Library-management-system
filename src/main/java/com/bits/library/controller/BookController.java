package com.bits.library.controller;

import com.bits.library.dto.BookAuthorDTO;
import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.exception.DuplicateResourceException;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.service.AuthorService;
import com.bits.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    // LIST – GET /books  (uses inner join query to show book+author data)
    @GetMapping
    public String listBooks(Model model,
                            @RequestParam(required = false) String genre) {
        List<BookAuthorDTO> booksWithAuthors = bookService.getAllBooksWithAuthorDetails();
        model.addAttribute("booksWithAuthors", booksWithAuthors);
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("genre", genre);
        return "books/list";
    }

    // SHOW ADD FORM – GET /books/new
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("pageTitle", "Add New Book");
        return "books/form";
    }

    // HANDLE ADD FORM SUBMIT – POST /books
    @PostMapping
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            return "books/form";
        }
        try {
            bookService.saveBook(book);
            redirectAttrs.addFlashAttribute("successMessage",
                "Book '" + book.getTitle() + "' added successfully!");
            return "redirect:/books";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            return "books/form";
        }
    }

    // SHOW EDIT FORM – GET /books/{id}/edit
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("pageTitle", "Edit Book");
        return "books/form";
    }

    // HANDLE EDIT FORM SUBMIT – POST /books/{id}
    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            book.setId(id);
            return "books/form";
        }
        try {
            bookService.updateBook(id, book);
            redirectAttrs.addFlashAttribute("successMessage",
                "Book updated successfully!");
            return "redirect:/books";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            book.setId(id);
            return "books/form";
        }
    }

    // VIEW SINGLE BOOK – GET /books/{id}
    @GetMapping("/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        model.addAttribute("book", book);
        return "books/view";
    }
}
