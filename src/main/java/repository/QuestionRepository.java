package repository;

import java.util.List;
import model.Question;

public interface QuestionRepository {
    List<Question> getAllQuestions();
    void addQuestion(Question question);
    Question getQuestionById(int id);
    void updateQuestion(Question question);
    void deleteQuestion(int id);
    List<Question> getQuestionsByQuizId(int quizId);
}