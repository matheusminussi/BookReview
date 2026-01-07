package com.matheus.bookReview.controller;


import com.matheus.bookReview.model.Livro;
import com.matheus.bookReview.model.Resenha;
import com.matheus.bookReview.model.User;
import com.matheus.bookReview.repository.LivroRepository;
import com.matheus.bookReview.repository.ResenhaRepository;
import com.matheus.bookReview.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ResenhaController {

    private final ResenhaRepository resenhaRepository;
    private final LivroRepository livroRepository;
    private final UserRepository userRepository;

    public ResenhaController(ResenhaRepository resenhaRepository,
                             LivroRepository livroRepository,
                             UserRepository userRepository) {
        this.resenhaRepository = resenhaRepository;
        this.livroRepository = livroRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/resenhas/nova")
    public String novaResenha(Model model) {
        model.addAttribute("livros", livroRepository.findAll());
        return "nova-resenha";
    }

    @PostMapping("/resenhas")
    public String salvarResenha(
            @RequestParam String titulo,
            @RequestParam String autor,
            @RequestParam String texto,
            @RequestParam Integer nota
    ) {
        // cria ou reutiliza livro
        Livro livro = new Livro();
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livroRepository.save(livro);

        // usuário fake por enquanto
        User user = userRepository.findAll().stream().findFirst().orElse(null);

        Resenha resenha = new Resenha();
        resenha.setLivro(livro);
        resenha.setTexto(texto);
        resenha.setNota(nota);
        resenha.setUser(user);

        resenhaRepository.save(resenha);

        return "redirect:/";
    }
}