package repository;

import java.util.List;
import model.Quiz;

public interface QuizRepository {
    List<Quiz> getAllQuizzes();
    void addQuiz(Quiz quiz);
    Quiz getQuizById(int id);
    void updateQuiz(Quiz quiz);
    void deleteQuiz(int id);
    List<Quiz> getQuizzesByCategoryId(int categoryId);
}