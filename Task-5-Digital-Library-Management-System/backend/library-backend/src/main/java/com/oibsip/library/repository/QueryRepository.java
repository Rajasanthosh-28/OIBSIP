package com.oibsip.library.repository;

import com.oibsip.library.model.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QueryRepository extends JpaRepository<Query, Long> {

    List<Query> findByStatus(String status);

    List<Query> findByEmail(String email);

    List<Query> findAllByOrderBySubmittedAtDesc();
}