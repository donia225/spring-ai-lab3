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
- Ollama (modèle Qwen 2.5 3B)
- Maven
- Postman
- Jackson

## 3 - Fonctionnalités réalisées

### Création des records Java

J'ai commencé par créer deux records Question et Quiz pour représenter les données du QCM. J'ai également créé un record QuizRequest pour représenter le DTO de requéte.

### Création de l'énumération Difficulty et ajout des contraintes de validation

J'ai créé une énumération Difficulty pour définir les différents niveaux de difficulté du quiz. j'ai également modifié le record QuizRequest pour ajouter des validations comme @NotBlank, @NotNull.

### Configuration du ChatClient pour les réponses structurées

J'ai créé une classe de configuration appelée AiConfig afin d'exposer un ChatClient configuré pour demander des réponses au format JSON.

### Création du service QuizGenerationService

Ce service permet de communiquer avec le LLM via ChatClient, de récupérer une réponse au format JSON et de la convertir en objet Java de type Quiz.

J'ai implémenté trois méthodes principales :
- generateQuiz() : pour générer le quiz et convertir la réponse JSON en objet Java.
- buildPrompt() : pour construire le prompt à partir du sujet, du niveau de difficulté et du nombre de questions.
- validateQuiz() : pour vérifier les données du quiz généré.

### Ajout des contraintes de validation sur les records Question et Quiz

J'ai ajouté des contraintes de validation sur le record Question afin que le validateur puisse vérifier les données générées.
J'ai également ajouté des contraintes sur le record Quiz. L'annotation @Valid permet d'effectuer une validation imbriquée afin que chaque objet Question contenu dans le quiz soit également validé.

### Création du contrôleur REST QuizController

Le contrôleur QuizController expose l'endpoint /api/quiz/generate, qui reçoit un QuizRequest, valide les données, appelle le service QuizGenerationService et renvoie le quiz généré au format JSON.

### Création de la classe GlobalExceptionHandler

J'ai créé une classe GlobalExceptionHandler pour gérer les messages d'erreur de l'application et les rendre clairs, lisibles et uniformes.

### Test l'API avec Postman

<img width="1457" height="892" alt="quiz-test" src="https://github.com/user-attachments/assets/77f70cca-bf64-4097-bbbe-03ff865e806c" />

### Compétences acquises

Dans ce lab, j'ai appris à transformer les réponses d'un LLM en objets Java et à créer des records pour modéliser un QCM. J'ai également défini une énumération Difficulty pour les niveaux de difficulté, configuré le ChatClient pour obtenir des réponses au format JSON, implémenté le service de génération et appliqué des contraintes de validation.

Enfin, j'ai exposé ces fonctionnalités à travers un endpoint REST et testé l'API avec Postman.






