package com.example.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.app.entities.*;

public interface QuizRepo extends JpaRepository<QuizEntity, Long> {
}
