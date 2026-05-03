package com.bits.library.controller;

import com.bits.library.service.AuthorService;
import com.bits.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final AuthorService authorService;
    private final BookService bookService;

    public HomeController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalAuthors", authorService.getAllAuthors().size());
        model.addAttribute("totalBooks", bookService.getAllBooks().size());
        return "home";
    }
}
