package com.learning.milionaar.service;

import com.learning.milionaar.model.Score;
import com.learning.milionaar.repository.ScoreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreService {

    private final ScoreRepository scoreRepository;

    public ScoreService(ScoreRepository scoreRepository) {
        this.scoreRepository = scoreRepository;
    }

    public void saveScore(String playerName, long prize) {
        String cleanName = (playerName == null || playerName.isBlank()) ? "Player" : playerName.trim();
        scoreRepository.save(new Score(cleanName, prize));
    }

    public List<Score> getTopScores() {
        return scoreRepository.findTop10ByOrderByPrizeDescPlayedAtDesc();
    }
}