package com.learning.milionaar.service;

import com.learning.milionaar.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GameService {

    public static final long[] PRIZES = {
            100L, 200L, 500L, 1_000L, 2_000L,
            5_000L, 10_000L, 25_000L, 50_000L, 100_000L
    };

    private final QuestionService questionService;

    private List<Question> questions = new ArrayList<>();
    private int step = 0;
    private long prize = 0;
    private long safePrize = 0;
    private boolean canUse5050 = true;
    private List<Integer> hiddenOptions = new ArrayList<>();
    private boolean gameOver = false;
    private String message = "";

    public GameService(QuestionService questionService) {
        this.questionService = questionService;
    }

    public void startNewGame() {
        questions = questionService.pickRandomQuestions(PRIZES.length);
        step = 0;
        prize = 0;
        safePrize = 0;
        canUse5050 = true;
        hiddenOptions = new ArrayList<>();
        gameOver = questions.isEmpty();
        message = "";
        if (questions.isEmpty()) {
            message = "Нет вопросов";
        }
    }

    public Question getCurrentQuestion() {
        if (gameOver || step >= questions.size()) {
            return null;
        }
        return questions.get(step);
    }

    public void answer(int option) {
        Question q = getCurrentQuestion();
        if (q == null) {
            return;
        }

        if (option == q.getCorrectOption()) {
            prize = PRIZES[step];
            if (step == 3) safePrize = 1_000L;
            if (step == 7) safePrize = 25_000L;

            hiddenOptions = new ArrayList<>();
            step++;

            if (step == questions.size()) {
                gameOver = true;
                message = "Победа! Выиграно: " + prize + " €";
            }
        } else {
            prize = safePrize;
            gameOver = true;
            message = "Неверно! Итог: " + prize + " €";
        }
    }

    public void use5050() {
        Question q = getCurrentQuestion();
        if (!canUse5050 || q == null) {
            return;
        }

        List<Integer> toHide = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            if (i != q.getCorrectOption() && toHide.size() < 2) {
                toHide.add(i);
            }
        }
        hiddenOptions = toHide;
        canUse5050 = false;
    }

    public void takeMoney() {
        if (!gameOver) {
            gameOver = true;
            message = "Забрано: " + prize + " €";
        }
    }

    public int getStep() {
        return step;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public long getPrize() {
        return prize;
    }

    public long getSafePrize() {
        return safePrize;
    }

    public boolean isCanUse5050() {
        return canUse5050;
    }

    public List<Integer> getHiddenOptions() {
        return hiddenOptions;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getMessage() {
        return message;
    }
}