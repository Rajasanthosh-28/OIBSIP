package com.oibsip.library.service;

import com.oibsip.library.model.Book;
import com.oibsip.library.model.BookIssue;
import com.oibsip.library.model.Fine;
import com.oibsip.library.model.User;
import com.oibsip.library.repository.BookIssueRepository;
import com.oibsip.library.repository.BookRepository;
import com.oibsip.library.repository.FineRepository;
import com.oibsip.library.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BookIssueService {

    private final BookIssueRepository bookIssueRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final FineRepository fineRepository;

    public BookIssueService(
            BookIssueRepository bookIssueRepository,
            BookRepository bookRepository,
            UserRepository userRepository,
            FineRepository fineRepository) {

        this.bookIssueRepository = bookIssueRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.fineRepository = fineRepository;
    }

    @Transactional
    public BookIssue issueBook(Long userId, Long bookId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!user.isEnabled()) {
            throw new RuntimeException("User account is disabled");
        }

        if (book.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Book is not available");
        }

        book.setAvailableQuantity(book.getAvailableQuantity() - 1);
        bookRepository.save(book);

        BookIssue issue = new BookIssue();
        issue.setUser(user);
        issue.setBook(book);
        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(LocalDate.now().plusDays(14));
        issue.setStatus("ISSUED");

        return bookIssueRepository.save(issue);
    }

    @Transactional
    public BookIssue returnBook(Long issueId) {

        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        if (!"ISSUED".equals(issue.getStatus())) {
            throw new RuntimeException("Book has already been returned");
        }

        LocalDate returnDate = LocalDate.now();

        issue.setReturnDate(returnDate);
        issue.setStatus("RETURNED");

        Book book = issue.getBook();
        book.setAvailableQuantity(book.getAvailableQuantity() + 1);

        bookRepository.save(book);

        long overdueDays = Math.max(
                0,
                ChronoUnit.DAYS.between(issue.getDueDate(), returnDate)
        );

        if (overdueDays > 0) {

            Fine fine = new Fine();
            fine.setBookIssue(issue);
            fine.setAmount(overdueDays * 5.0);
            fine.setPaid(false);

            fineRepository.save(fine);
        }

        return bookIssueRepository.save(issue);
    }

    public List<BookIssue> getAllIssues() {
        return bookIssueRepository.findAll();
    }

    public List<BookIssue> getUserIssues(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookIssueRepository.findByUser(user);
    }

    public List<BookIssue> getActiveIssues() {
        return bookIssueRepository.findByStatusOrderByDueDateAsc("ISSUED");
    }
}