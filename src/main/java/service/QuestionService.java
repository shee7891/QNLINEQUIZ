package service;

import java.util.List;
import model.Question;
import repository.QuestionRepository;

public class QuestionService {
    private QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<Question> getAllQuestions() {
        return questionRepository.getAllQuestions();
    }

    public void addQuestion(Question question) {
        questionRepository.addQuestion(question);
    }

    public Question getQuestionById(int id) {
        return questionRepository.getQuestionById(id);
    }

    public void updateQuestion(Question question) {
        questionRepository.updateQuestion(question);
    }

    public void deleteQuestion(int id) {
        questionRepository.deleteQuestion(id);
    }

    public List<Question> getQuestionsByQuizId(int quizId) {
        return questionRepository.getQuestionsByQuizId(quizId);
    }
}
