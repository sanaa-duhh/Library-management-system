package com.bits.library.controller;

import com.bits.library.entity.Author;
import com.bits.library.exception.DuplicateResourceException;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // LIST – GET /authors
    @GetMapping
    public String listAuthors(Model model,
                              @RequestParam(required = false) String search) {
        List<Author> authors;
        if (search != null && !search.isBlank()) {
            authors = authorService.searchAuthorsByName(search);
            model.addAttribute("search", search);
        } else {
            authors = authorService.getAllAuthors();
        }
        model.addAttribute("authors", authors);
        return "authors/list";
    }

    // SHOW ADD FORM – GET /authors/new
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "authors/form";
    }

    // HANDLE ADD FORM SUBMIT – POST /authors
    @PostMapping
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
        try {
            authorService.saveAuthor(author);
            redirectAttrs.addFlashAttribute("successMessage",
                "Author '" + author.getName() + "' added successfully!");
            return "redirect:/authors";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
    }

    // SHOW EDIT FORM – GET /authors/{id}/edit
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Author author = authorService.getAuthorById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        model.addAttribute("author", author);
        model.addAttribute("pageTitle", "Edit Author");
        return "authors/form";
    }

    // HANDLE EDIT FORM SUBMIT – POST /authors/{id}
    @PostMapping("/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Author");
            author.setId(id);
            return "authors/form";
        }
        try {
            authorService.updateAuthor(id, author);
            redirectAttrs.addFlashAttribute("successMessage",
                "Author updated successfully!");
            return "redirect:/authors";
        } catch (DuplicateResourceException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("pageTitle", "Edit Author");
            author.setId(id);
            return "authors/form";
        }
    }

    // VIEW SINGLE AUTHOR – GET /authors/{id}
    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Long id, Model model) {
        Author author = authorService.getAuthorById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        model.addAttribute("author", author);
        return "authors/view";
    }
}
