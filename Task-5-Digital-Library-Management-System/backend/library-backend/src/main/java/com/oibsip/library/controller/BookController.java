package com.oibsip.library.controller;

import com.oibsip.library.model.Book;
import com.oibsip.library.repository.BookRepository;
import com.oibsip.library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "http://localhost:5173"
})
public class BookController {

    private final BookService bookService;
    private final BookRepository bookRepository;

    public BookController(
            BookService bookService,
            BookRepository bookRepository) {

        this.bookService = bookService;
        this.bookRepository = bookRepository;
    }

    @GetMapping("/books")
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @GetMapping("/books/search")
    public ResponseEntity<List<Book>> searchBooks(
            @RequestParam String keyword) {

        List<Book> results = new ArrayList<>();

        results.addAll(
                bookRepository.findByTitleContainingIgnoreCase(keyword));

        for (Book book : bookRepository.findByAuthorContainingIgnoreCase(keyword)) {
            if (!results.contains(book)) {
                results.add(book);
            }
        }

        return ResponseEntity.ok(results);
    }

    @GetMapping("/books/category/{category}")
    public ResponseEntity<List<Book>> getBooksByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                bookRepository.findByCategoryIgnoreCase(category));
    }

    @GetMapping("/books/available")
    public ResponseEntity<List<Book>> getAvailableBooks() {
        return ResponseEntity.ok(
                bookRepository.findByAvailableQuantityGreaterThan(0));
    }

    @PostMapping("/admin/books")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {

        Book savedBook = bookService.addBook(book);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    @PutMapping("/admin/books/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody Book book) {

        return ResponseEntity.ok(bookService.updateBook(id, book));
    }

    @DeleteMapping("/admin/books/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.ok("Book deleted successfully");
    }
}