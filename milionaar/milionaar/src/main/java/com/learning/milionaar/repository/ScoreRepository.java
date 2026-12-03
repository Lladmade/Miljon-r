package com.learning.milionaar.repository;

import com.learning.milionaar.model.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {
    List<Score> findTop10ByOrderByPrizeDescPlayedAtDesc();
}