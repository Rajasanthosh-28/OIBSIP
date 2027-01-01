package com.oibsip.library.controller;

import com.oibsip.library.model.BookIssue;
import com.oibsip.library.service.BookIssueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500",
        "http://localhost:5173"
})
public class BookIssueController {

    private final BookIssueService bookIssueService;

    public BookIssueController(BookIssueService bookIssueService) {
        this.bookIssueService = bookIssueService;
    }

    @PostMapping("/user/issues")
    public ResponseEntity<BookIssue> issueBook(
            @RequestBody Map<String, Long> request) {

        BookIssue issue = bookIssueService.issueBook(
                request.get("userId"),
                request.get("bookId")
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(issue);
    }

    @PutMapping("/user/issues/{issueId}/return")
    public ResponseEntity<BookIssue> returnBook(
            @PathVariable Long issueId) {

        return ResponseEntity.ok(
                bookIssueService.returnBook(issueId));
    }

    @GetMapping("/user/issues/{userId}")
    public ResponseEntity<?> getUserIssues(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                bookIssueService.getUserIssues(userId));
    }

    @GetMapping("/admin/issues")
    public ResponseEntity<?> getAllIssues() {

        return ResponseEntity.ok(
                bookIssueService.getAllIssues());
    }

    @GetMapping("/admin/issues/active")
    public ResponseEntity<?> getActiveIssues() {

        return ResponseEntity.ok(
                bookIssueService.getActiveIssues());
    }
}