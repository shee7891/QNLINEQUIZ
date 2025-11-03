package controller;

import java.util.List;
import java.util.Scanner;
import service.QuestionService;
import model.Question;

public class QuestionController {
    private QuestionService questionService;
    private Scanner scanner;

    public QuestionController(QuestionService questionService, Scanner scanner) {
        this.questionService = questionService;
        this.scanner = scanner;
    }

    public void viewQuestions() {
        List<Question> questions = questionService.getAllQuestions();
        System.out.println("Questions:");
        for (Question question : questions) {
            System.out.println(question.getId() + ". " + question.getQuestionText());
        }
    }

    public void addQuestion() {
        System.out.print("Enter question text: ");
        String questionText = scanner.nextLine();
        System.out.print("Enter quiz id: ");
        int quizId = Integer.parseInt(scanner.nextLine());
        // Get options and correct answer from user
        String[] options = new String[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter option " + (i + 1) + ": ");
            options[i] = scanner.nextLine();
        }
        System.out.print("Enter correct answer: ");
        String correctAnswer = scanner.nextLine();
        Question question = new Question(0, questionText, quizId, options, correctAnswer);
        questionService.addQuestion(question);
        System.out.println("Question added successfully!");
    }

    public void updateQuestion() {
        System.out.print("Enter question id: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new question text: ");
        String questionText = scanner.nextLine();
        System.out.print("Enter new quiz id: ");
        int quizId = Integer.parseInt(scanner.nextLine());
        // Get new options and correct answer from user
        String[] options = new String[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter new option " + (i + 1) + ": ");
            options[i] = scanner.nextLine();
        }
        System.out.print("Enter new correct answer: ");
        String correctAnswer = scanner.nextLine();
        Question question = new Question(id, questionText, quizId, options, correctAnswer);
        questionService.updateQuestion(question);
        System.out.println("Question updated successfully!");
    }

    public void deleteQuestion() {
        System.out.print("Enter question id: ");
        int id = Integer.parseInt(scanner.nextLine());
        questionService.deleteQuestion(id);
        System.out.println("Question deleted successfully!");
    }
}