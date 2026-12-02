package com.example.quiz.model;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record Quiz(
    @NotBlank (message = "Le sujet du quiz ne doit pas être vide")
    String topic,
    
    @NotEmpty (message = "Le quiz doit contenir au moins une question")
    List<@Valid Question> questions
) {

}
