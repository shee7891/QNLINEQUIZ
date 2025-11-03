
package service;

import model.Quiz;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.QuizRepository;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuizServiceTest {

    @Mock
    private QuizRepository quizRepository;

    @InjectMocks
    private QuizService quizService;

    @Test
    void getAllQuizzes_returnsRepositoryList() {
        Quiz quiz = new Quiz(1, "Math Quiz", 5);
        when(quizRepository.getAllQuizzes()).thenReturn(Arrays.asList(quiz));
        List<Quiz> list = quizService.getAllQuizzes();
        assertEquals(1, list.size());
        assertEquals("Math Quiz", list.get(0).getName());
        verify(quizRepository).getAllQuizzes();
    }

    @Test
    void addQuiz_delegates() {
        Quiz quiz = new Quiz(2, "Science", 3);
        quizService.addQuiz(quiz);
        verify(quizRepository).addQuiz(quiz);
    }

    @Test
    void getQuizById_delegatesAndReturns() {
        Quiz quiz = new Quiz(3, "GK", 1);
        when(quizRepository.getQuizById(3)).thenReturn(quiz);
        Quiz got = quizService.getQuizById(3);
        assertEquals("GK", got.getName());
        verify(quizRepository).getQuizById(3);
    }

    @Test
    void updateQuiz_delegates() {
        Quiz quiz = new Quiz(4, "Updated", 1);
        quizService.updateQuiz(quiz);
        verify(quizRepository).updateQuiz(quiz);
    }

    @Test
    void deleteQuiz_delegates() {
        quizService.deleteQuiz(9);
        verify(quizRepository).deleteQuiz(9);
    }

    @Test
    void getQuizzesByCategoryId_returnsList() {
        Quiz quiz = new Quiz(5, "Cat", 99);
        when(quizRepository.getQuizzesByCategoryId(99)).thenReturn(Arrays.asList(quiz));
        List<Quiz> list = quizService.getQuizzesByCategoryId(99);
        assertEquals(1, list.size());
        verify(quizRepository).getQuizzesByCategoryId(99);
    }
}
