package controller;
import java.util.List;
import java.util.Scanner;
import service.QuizService;
import model.Quiz;

public class QuizController {
    private QuizService quizService;
    private Scanner scanner;

    public QuizController(QuizService quizService, Scanner scanner) {
        this.quizService = quizService;
        this.scanner = scanner;
    }

    public void viewQuizzes() {
        List<Quiz> quizzes = quizService.getAllQuizzes();
        System.out.println("Quizzes:");
        for (Quiz quiz : quizzes) {
            System.out.println(quiz.getId() + ". " + quiz.getName());
        }
    }

    public void addQuiz() {
        System.out.print("Enter quiz name: ");
        String name = scanner.nextLine();
        System.out.print("Enter category id: ");
        int categoryId = Integer.parseInt(scanner.nextLine());
        Quiz quiz = new Quiz(0, name, categoryId);
        quizService.addQuiz(quiz);
        System.out.println("Quiz added successfully!");
    }

    public void updateQuiz() {
        System.out.print("Enter quiz id: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter new quiz name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new category id: ");
        int categoryId = Integer.parseInt(scanner.nextLine());
        Quiz quiz = new Quiz(id, name, categoryId);
        quizService.updateQuiz(quiz);
        System.out.println("Quiz updated successfully!");
    }

    public void deleteQuiz() {
        System.out.print("Enter quiz id: ");
        int id = Integer.parseInt(scanner.nextLine());
        quizService.deleteQuiz(id);
        System.out.println("Quiz deleted successfully!");
    }
}