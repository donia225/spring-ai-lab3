package com.example.quiz.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.model.Quiz;
import com.example.quiz.model.QuizRequest;
import com.example.quiz.service.QuizGenerationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {
    private final QuizGenerationService quizService;

    public QuizController(QuizGenerationService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/generate")
    public ResponseEntity<Quiz> generateQuiz(@Valid @RequestBody QuizRequest request) {
         System.out.println("Requête reçue : " + request);
        Quiz quiz = quizService.generateQuiz(request);
        return ResponseEntity.ok(quiz);
    }

}
