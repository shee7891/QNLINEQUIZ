
package service;

import model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.QuestionRepository;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuestionServiceTest {

    @Mock
    private QuestionRepository questionRepository;

    @InjectMocks
    private QuestionService questionService;

    private Question q;

    @BeforeEach
    void setUp() {
        q = new Question(1, "2+2?", "4", 10, 5);
    }

    @Test
    void getAllQuestions_returnsRepositoryValue() {
        when(questionRepository.getAllQuestions()).thenReturn(Arrays.asList(q));
        List<Question> list = questionService.getAllQuestions();
        assertEquals(1, list.size());
        assertEquals("2+2?", list.get(0).getQuestionText());
        verify(questionRepository).getAllQuestions();
    }

    @Test
    void addQuestion_callsRepository() {
        questionService.addQuestion(q);
        ArgumentCaptor<Question> captor = ArgumentCaptor.forClass(Question.class);
        verify(questionRepository).addQuestion(captor.capture());
        assertEquals(10, captor.getValue().getQuizId());
    }

    @Test
    void getQuestionById_returnsMocked() {
        when(questionRepository.getQuestionById(1)).thenReturn(q);
        Question got = questionService.getQuestionById(1);
        assertNotNull(got);
        assertEquals(1, got.getId());
        verify(questionRepository).getQuestionById(1);
    }

    @Test
    void updateQuestion_forwards() {
        questionService.updateQuestion(q);
        verify(questionRepository).updateQuestion(q);
    }

    @Test
    void deleteQuestion_forwards() {
        questionService.deleteQuestion(7);
        verify(questionRepository).deleteQuestion(7);
    }

    @Test
    void getQuestionsByQuizId_returnsList() {
        when(questionRepository.getQuestionsByQuizId(10)).thenReturn(Arrays.asList(q));
        List<Question> result = questionService.getQuestionsByQuizId(10);
        assertEquals(1, result.size());
        verify(questionRepository).getQuestionsByQuizId(10);
    }
}
