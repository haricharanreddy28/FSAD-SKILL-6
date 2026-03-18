package com.example.librarydemo.controller;

import com.example.librarydemo.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LibraryController {

    private static final List<Book> bookCatalog = new ArrayList<>(List.of(
            new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 299.99),
            new Book(2, "To Kill a Mockingbird", "Harper Lee", 349.50),
            new Book(3, "1984", "George Orwell", 199.00),
            new Book(4, "Pride and Prejudice", "Jane Austen", 249.75),
            new Book(5, "The Catcher in the Rye", "J.D. Salinger", 319.00)
    ));

    private final List<Book> addedBooks = new ArrayList<>();

    // GET /welcome
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Library Management System!";
    }

    // GET /count
    @GetMapping("/count")
    public int count() {
        return bookCatalog.size();
    }

    // GET /price
    @GetMapping("/price")
    public double price() {
        return 299.99;
    }

    // GET /books
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookCatalog;
    }

    // GET /books/{id}
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        return bookCatalog.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // GET /search?title=xyz
    @GetMapping("/search")
    public List<Book> searchByTitle(@RequestParam String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : bookCatalog) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }

    // GET /author/{name}
    @GetMapping("/author/{name}")
    public String getByAuthor(@PathVariable String name) {
        return "Fetching books written by author: " + name;
    }

    // POST /addbook
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        addedBooks.add(book);
        return "Book added successfully: " + book.getTitle();
    }

    // GET /viewbooks
    @GetMapping("/viewbooks")
    public List<Book> viewAddedBooks() {
        return addedBooks;
    }
}
