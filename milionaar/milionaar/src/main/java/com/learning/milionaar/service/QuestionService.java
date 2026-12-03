package com.learning.milionaar.service;

import com.learning.milionaar.model.Question;
import com.learning.milionaar.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final Random random = new Random();

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public long getQuestionsCount() {
        return questionRepository.count();
    }

    public List<Question> pickRandomQuestions(int maxCount) {
        List<Question> all = new ArrayList<>(questionRepository.findAll());
        Collections.shuffle(all, random);
        int count = Math.min(maxCount, all.size());
        return new ArrayList<>(all.subList(0, count));
    }

    public void addQuestion(Question question) {
        questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }
}