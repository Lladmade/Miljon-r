package com.learning.milionaar.service;

import com.learning.milionaar.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Service
public class GameService {

    public static final long[] PRIZES = {
            100L, 200L, 500L, 1_000L, 2_000L,
            5_000L, 10_000L, 25_000L, 50_000L, 100_000L
    };

    private final QuestionService questionService;
    private final Random random = new Random();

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
        hiddenOptions.clear();
        gameOver = questions.isEmpty();
        if (questions.isEmpty()) {
            message = "Добавь вопросы в разделе /admin";
        } else {
            message = "";
        }
    }

    public Question getCurrentQuestion() {
        if (gameOver || step < 0 || step >= questions.size()) {
            return null;
        }
        return questions.get(step);
    }

    public void answer(int option) {
        Question current = getCurrentQuestion();
        if (gameOver || current == null) {
            return;
        }

        if (option == current.getCorrectOption()) {
            prize = PRIZES[step];
            if (step == 3) safePrize = 1_000L;
            if (step == 7) safePrize = 25_000L;

            hiddenOptions.clear();
            step++;

            if (step >= questions.size()) {
                gameOver = true;
                message = "Победа! Вы выиграли " + prize + " €!";
            }
        } else {
            prize = safePrize;
            gameOver = true;
            message = "Неверно! Итоговый выигрыш: " + prize + " €.";
        }
    }

    public void use5050() {
        Question q = getCurrentQuestion();
        if (!canUse5050 || q == null) {
            return;
        }

        List<Integer> wrong = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            if (i != q.getCorrectOption()) {
                wrong.add(i);
            }
        }
        Collections.shuffle(wrong, random);

        hiddenOptions = List.of(wrong.get(0), wrong.get(1));
        canUse5050 = false;
    }

    public void takeMoney() {
        if (gameOver) {
            return;
        }
        gameOver = true;
        message = "Вы забрали " + prize + " €.";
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