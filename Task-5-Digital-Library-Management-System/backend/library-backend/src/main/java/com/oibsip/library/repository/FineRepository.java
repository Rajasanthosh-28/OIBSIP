package com.oibsip.library.repository;

import com.oibsip.library.model.Fine;
import com.oibsip.library.model.BookIssue;
import com.oibsip.library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FineRepository extends JpaRepository<Fine, Long> {

    Optional<Fine> findByBookIssue(BookIssue bookIssue);

    List<Fine> findByPaid(boolean paid);

    List<Fine> findByBookIssueUser(User user);

    List<Fine> findByBookIssueUserAndPaid(User user, boolean paid);
}