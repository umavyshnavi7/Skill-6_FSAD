package com.library.demo;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class LibraryController {

    private final List<Book> bookList = new ArrayList<>();

    // Task 2: Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // Task 3: Total book count
    @GetMapping("/count")
    public int count() {
        return 150;
    }

    // Task 4: Sample book price
    @GetMapping("/price")
    public double price() {
        return 29.99;
    }

    // Task 5: List of book titles
    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("The Great Gatsby", "To Kill a Mockingbird", "1984", "Pride and Prejudice");
    }

    // Task 6: Book details by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id + " | Title: The Great Gatsby | Author: F. Scott Fitzgerald";
    }

    // Task 7: Search by title request parameter
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Search result for title: " + title;
    }

    // Task 8: Author details by name
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Author details for: " + name;
    }

    // Task 9: Add a book via POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully: " + book.getTitle();
    }

    // Task 10: View all added books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}
