package com.example.quiz.service;

import java.util.Set;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.example.quiz.model.Difficulty;
import com.example.quiz.model.Question;
import com.example.quiz.model.Quiz;
import com.example.quiz.model.QuizRequest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service 
public class QuizGenerationService {
    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;
    private final Validator validator;

    public QuizGenerationService (ChatClient quizChatClient, ObjectMapper objectMapper, Validator validator){
        this.chatClient = quizChatClient;
        this.objectMapper = objectMapper;
        this.validator = validator;
    }

   public Quiz generateQuiz(QuizRequest request) {

    String prompt = buildPrompt(
        request.topic(),
        request.level(),
        request.numberOfQuestions()
    );

    String jsonResponse = chatClient.prompt(prompt)
                                    .call()
                                    .content();

    
    System.out.println("JSON généré par Ollama : " + jsonResponse);

   try {
    Quiz quiz = objectMapper.readValue(jsonResponse, Quiz.class);
    System.out.println("Objet Quiz après mapping : " + quiz);

    validateQuiz(quiz);
    return quiz;

} catch (JacksonException e) {
    e.printStackTrace();

    throw new RuntimeException(
        "Erreur lors du mapping du JSON vers l'objet Quiz", e
    );
}
}

private String buildPrompt(String topic, Difficulty level, int numberOfQuestions) {

    String levelInstructions = switch (level) {
        case EASY -> "Pose des questions sur les concepts de base, " +
                     "les annotations courantes et leur rôle.";

        case MEDIUM -> "Pose des questions sur l'utilisation pratique, " +
                       "l'injection de dépendances, les configurations " +
                       "et les différences entre plusieurs concepts. " +
                       "Évite les questions de simple définition.";

        case HARD -> "Pose des questions avancées sur l'architecture, " +
                     "les configurations complexes, les tests " +
                     "et la résolution de problèmes.";
    };

    return """
        Tu es un formateur expérimenté en informatique.

        Sujet : %s
        Niveau : %s
        Nombre de questions : %d

        Consignes pour ce niveau :
        %s

        Utilise uniquement des concepts, méthodes et annotations
        réels et documentés.
        N'invente pas de méthodes ou de classes.
        Varie les concepts abordés.
        Ne répète pas les mêmes questions.
        Chaque question doit avoir 4 options différentes
        et une seule bonne réponse.

        Retourne uniquement un JSON valide contenant :
        - topic : String
        - questions : liste de questions

        Chaque question contient :
        - question : String
        - options : liste de 4 String
        - correctAnswer : String
        - explanation : String

        Le JSON doit contenir exactement %d questions.
        Aucun texte en dehors du JSON.
        """.formatted(
            topic,
            level,
            numberOfQuestions,
            levelInstructions,
            numberOfQuestions
        );
}
    

   private void validateQuiz(Quiz quiz) {
    for (Question q : quiz.questions()) {
        if (q.options() == null) {
            throw new IllegalArgumentException("Les options ne peuvent pas être null.");
        }
        if (q.options().size() != 4) {
            throw new IllegalArgumentException(
                String.format("La question \"%s\" possède %d options ; exactement 4 sont requises.",
                q.question(), q.options().size()));
        }
        if (!q.options().contains(q.correctAnswer())) {
            throw new IllegalArgumentException(
                String.format("La réponse correcte \"%s\" n'est pas parmi les options de la question \"%s\".",
                q.correctAnswer(), q.question()));
        }
    }
    // Validation Bean Validation supplémentaire
    Set<ConstraintViolation<Quiz>> violations = validator.validate(quiz);
    if (!violations.isEmpty()) {
        StringBuilder sb = new StringBuilder();
        for (ConstraintViolation<Quiz> v : violations) {
            sb.append(v.getPropertyPath()).append(": ").append(v.getMessage()).append("; ");
        }
        throw new IllegalArgumentException("Violations de validation : " + sb.toString());
    }
}


}
