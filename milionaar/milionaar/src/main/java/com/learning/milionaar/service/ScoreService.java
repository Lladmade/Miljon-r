package com.learning.milionaar.service;

import com.learning.milionaar.model.Score;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void saveScore(String playerName, long prize) {
        String name = "Игрок";
        if (playerName != null && !playerName.isBlank()) {
            name = playerName.trim();
        }
        Score score = new Score(name, prize);
        em.persist(score);
    }

    public List<Score> getTopScores() {
        TypedQuery<Score> query = em.createQuery(
                "SELECT s FROM Score s ORDER BY s.prize DESC, s.playedAt DESC",
                Score.class
        );
        query.setMaxResults(10);
        return query.getResultList();
    }
}