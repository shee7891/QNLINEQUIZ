package util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
import service.CategoryService;
import service.QuizService;
import service.QuestionService;
import repository.CategoryRepository;
import repository.QuizRepository;
import repository.QuestionRepository;
import repositoryImpl.CategoryRepositoryImpl;
import repositoryImpl.QuizRepositoryImpl;
import repositoryImpl.QuestionRepositoryImpl;
import model.Category;
import model.Question;
import model.Quiz;
import java.util.List;

public class MainApp {
    private static Connection connection;
    private static Scanner scanner = new Scanner(System.in);
    private static CategoryService categoryService;
    private static QuizService quizService;
    private static QuestionService questionService;

    public static void main(String[] args) {
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java", "root", "root");
            CategoryRepository categoryRepository = new CategoryRepositoryImpl(connection);
            categoryService = new CategoryService(categoryRepository);
            QuizRepository quizRepository = new QuizRepositoryImpl(connection);
            quizService = new QuizService(quizRepository);
            QuestionRepository questionRepository = new QuestionRepositoryImpl(connection);
            questionService = new QuestionService(questionRepository);

            while (true) {
                System.out.println("==== QUIZ APPLICATION ====");
                System.out.println("1. View Categories");
                System.out.println("2. Add Category");
                System.out.println("3. Add Quiz");
                System.out.println("4. Add Question");
                System.out.println("5. Start Quiz");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        viewCategories();
                        break;
                    case 2:
                        addCategory();
                        break;
                    case 3:
                        addQuiz();
                        break;
                    case 4:
                        addQuestion();
                        break;
                    case 5:
                        startQuiz();
                        break;
                    case 6:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice. Please choose a valid option.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewCategories() {
        System.out.println("Categories:");
        categoryService.getAllCategories().forEach(category -> System.out.println(category.getId() + ". " + category.getName()));
    }

    private static void addCategory() {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine();
        Category category = new Category(0, name);
        categoryService.addCategory(category);
        System.out.println("Category added successfully!");
    }

    private static void addQuiz() {
        System.out.print("Enter quiz name: ");
        String name = scanner.nextLine();
        System.out.print("Enter category id: ");
        int categoryId = Integer.parseInt(scanner.nextLine());
        Quiz quiz = new Quiz(0, name, categoryId);
        quizService.addQuiz(quiz);
        System.out.println("Quiz added successfully!");
    }

    private static void addQuestion() {
        System.out.print("Enter question text: ");
        String questionText = scanner.nextLine();
        System.out.print("Enter quiz id: ");
        int quizId = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter option 1: ");
        String option1 = scanner.nextLine();
        System.out.print("Enter option 2: ");
        String option2 = scanner.nextLine();
        System.out.print("Enter option 3: ");
        String option3 = scanner.nextLine();
        System.out.print("Enter option 4: ");
        String option4 = scanner.nextLine();
        System.out.print("Enter correct answer: ");
        String correctAnswer = scanner.nextLine();
        Question question = new Question(0, questionText, quizId, new String[]{option1, option2, option3, option4}, correctAnswer);
        questionService.addQuestion(question);
        System.out.println("Question added successfully!");
    }

    private static void startQuiz() {
        System.out.print("Enter quiz id: ");
        int quizId = Integer.parseInt(scanner.nextLine());
        List<Question> questions = questionService.getQuestionsByQuizId(quizId);
        int score = 0;
        for (Question question : questions) {
            System.out.println(question.getQuestionText());
            for (int i = 0; i < question.getOptions().length; i++) {
                System.out.println((i + 1) + ". " + question.getOptions()[i]);
            }
            System.out.print("Enter your answer: ");
            int answer = Integer.parseInt(scanner.nextLine()) - 1;
            if (question.getOptions()[answer].equals(question.getCorrectAnswer())) {
                score++;
            }
        }
        System.out.println("Your score: " + score + "/" + questions.size());
    }
}

