package com.example.quiz.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record QuizRequest(
    @NotBlank (message= "Le sujet du quiz ne doit pas étre vide")
    String topic,

    @NotNull (message="Le niveau de difficulté est obligatoire")
    Difficulty level,

    @NotNull(message = "Le nombre de questions est obligatoire")
    @Min(value = 1, message = "Il faut au moins une question")
    @Max(value = 20, message = "Pas plus de 20 questions pour éviter les temps de réponse trop longs ")
    Integer numberOfQuestions
) {

}
