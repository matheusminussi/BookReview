package com.matheus.bookReview.controller;


import com.matheus.bookReview.repository.ResenhaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ResenhaRepository resenhaRepository;

    public HomeController(ResenhaRepository resenhaRepository) {
        this.resenhaRepository = resenhaRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("resenhas", resenhaRepository.findAll());
        return "home";
    }
}