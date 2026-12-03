package com.learning.milionaar.controller;

import com.learning.milionaar.service.GameService;
import com.learning.milionaar.service.ScoreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GameController {

    private final GameService gameService;
    private final ScoreService scoreService;

    public GameController(GameService gameService, ScoreService scoreService) {
        this.gameService = gameService;
        this.scoreService = scoreService;
    }

    @GetMapping("/")
    public String home(Model model) {
        gameService.startNewGame();
        model.addAttribute("scores", scoreService.getTopScores());
        return "index";
    }

    @GetMapping("/game")
    public String game(Model model) {
        model.addAttribute("game", gameService);
        model.addAttribute("q", gameService.getCurrentQuestion());
        return "game";
    }

    @PostMapping("/answer")
    public String answer(@RequestParam int option) {
        gameService.answer(option);
        return "redirect:/game";
    }

    @PostMapping("/take")
    public String take() {
        gameService.takeMoney();
        return "redirect:/game";
    }

    @PostMapping("/save")
    public String save(@RequestParam String name) {
        scoreService.saveScore(name, gameService.getPrize());
        return "redirect:/";
    }
}