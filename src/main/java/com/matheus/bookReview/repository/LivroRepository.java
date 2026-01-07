package com.matheus.bookReview.repository;

import com.matheus.bookReview.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}