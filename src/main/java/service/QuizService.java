package service;

import java.util.List;
import repository.QuizRepository;
import model.Quiz;

public class QuizService {
    private QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.getAllQuizzes();
    }

    public void addQuiz(Quiz quiz) {
        quizRepository.addQuiz(quiz);
    }

    public Quiz getQuizById(int id) {
        return quizRepository.getQuizById(id);
    }

    public void updateQuiz(Quiz quiz) {
        quizRepository.updateQuiz(quiz);
    }

    public void deleteQuiz(int id) {
        quizRepository.deleteQuiz(id);
    }

    public List<Quiz> getQuizzesByCategoryId(int categoryId) {
        return quizRepository.getQuizzesByCategoryId(categoryId);
    }
}
