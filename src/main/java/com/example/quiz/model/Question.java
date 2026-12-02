package com.example.quiz.model;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record Question(
    @NotBlank(message = "Le texte de la question ne doit pas être vide")
    String question,

    @Size(min = 4, max = 4, message = "Il doit y avoir exactement 4 options")
    List<@NotBlank(message = "une option ne doit pas être vide") String> options,

    @NotBlank (message = "La réponse correcte ne doit pas être vide")
    String correctAnswer,
    
    @NotBlank (message = "L'explication ne doit pas être vide")
    String explanation

) {

}
