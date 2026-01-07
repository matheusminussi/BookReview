package com.matheus.bookReview.repository;


import com.matheus.bookReview.model.Resenha;
import com.matheus.bookReview.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenhaRepository extends JpaRepository<Resenha, Long> {

    List<Resenha> findByUser(User user);

    List<Resenha> findByLivroId(Long livroId);
}