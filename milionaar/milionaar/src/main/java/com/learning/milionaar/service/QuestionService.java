package com.learning.milionaar.service;

import com.learning.milionaar.model.Question;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class QuestionService {

    @PersistenceContext
    private EntityManager em;

    public List<Question> getAllQuestions() {
        TypedQuery<Question> query = em.createQuery("SELECT q FROM Question q", Question.class);
        return query.getResultList();
    }

    public long getQuestionsCount() {
        TypedQuery<Long> query = em.createQuery("SELECT COUNT(q) FROM Question q", Long.class);
        return query.getSingleResult();
    }

    public List<Question> pickRandomQuestions(int maxCount) {
        List<Question> all = new ArrayList<>(getAllQuestions());
        Collections.shuffle(all);

        int count = Math.min(maxCount, all.size());
        return all.subList(0, count);
    }

    @Transactional
    public void addQuestion(Question question) {
        em.persist(question);
    }

    @Transactional
    public void deleteQuestion(Long id) {
        Question q = em.find(Question.class, id);
        if (q != null) {
            em.remove(q);
        }
    }
}