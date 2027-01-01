package com.oibsip.library.repository;

import com.oibsip.library.model.BookIssue;
import com.oibsip.library.model.User;
import com.oibsip.library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    List<BookIssue> findByUser(User user);

    List<BookIssue> findByBook(Book book);

    List<BookIssue> findByStatus(String status);

    List<BookIssue> findByUserAndStatus(User user, String status);

    List<BookIssue> findByStatusOrderByDueDateAsc(String status);
}