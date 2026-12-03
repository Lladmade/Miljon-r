package com.learning.milionaar.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 500)
    private String prompt;

    @NotBlank
    @Column(nullable = false)
    private String optionA;

    @NotBlank
    @Column(nullable = false)
    private String optionB;

    @NotBlank
    @Column(nullable = false)
    private String optionC;

    @NotBlank
    @Column(nullable = false)
    private String optionD;

    // 1 = A, 2 = B, 3 = C, 4 = D
    @Min(1)
    @Max(4)
    @Column(nullable = false)
    private int correctOption;

    // 1 = легкий, 2 = средний, 3 = сложный
    @Min(1)
    @Max(3)
    @Column(nullable = false)
    private int difficulty = 1;

    public Question() {
    }

    public Question(String prompt, String optionA, String optionB, String optionC, String optionD,
                    int correctOption, int difficulty) {
        this.prompt = prompt;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
        this.difficulty = difficulty;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getOptionA() {
        return optionA;
    }

    public void setOptionA(String optionA) {
        this.optionA = optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public void setOptionB(String optionB) {
        this.optionB = optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public void setOptionC(String optionC) {
        this.optionC = optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public void setOptionD(String optionD) {
        this.optionD = optionD;
    }

    public int getCorrectOption() {
        return correctOption;
    }

    public void setCorrectOption(int correctOption) {
        this.correctOption = correctOption;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }
}