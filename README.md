# SPRING AI - Lab 3 : Structured Output et mapping vers des objets Java avec Spring AI

## 1 - Objectif du projet

Dans ce troisième lab, nous allons découvrir comment demander à un modèle de langage (LLM) de générer une réponse structurée et de la convertir en objets Java grâce
à Spring AI.
Nous allons également utiliser des record Java pour représenter des questions de type QCM, définir des enum pour limiter les valeurs possibles, valider les données
générées et exposer les fonctionnalités à travers une API REST.

## 2 - Technologies utilisées

- Java
- Spring Boot
- Spring AI
- Ollama
- Maven
- Postman

## 3 - Fonctionnalités réalisées

### Création des records Java

J'ai commencé par créer deux records Question et Quiz. J'ai egalement créer un record QuizRequest pour représenter le DTO de requéte.

### Création de l'énumération Difficulty et contraintes d'options

J'ai créer une classe enum nommée Difficulty. j'ai modifié aussi le record QuizRequest pour ajouter des validations comme @NotBlank, @NotNull.

### Configuration du ChatClient pour réponses structurées

J'ai créer une classe de configuration afin d'exposer le ChatClient spécialisé pour le mapping JSON.

