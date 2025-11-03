package repositoryImpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import repository.QuestionRepository;
import model.Question;

public class QuestionRepositoryImpl implements QuestionRepository {
    private Connection connection;

    public QuestionRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String query = "SELECT * FROM questions";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Question question = new Question(
                        resultSet.getInt("id"),
                        resultSet.getString("question_text"),
                        resultSet.getInt("quiz_id"),
                        // Assuming options and correct answer are stored in separate columns or tables
                        // For simplicity, let's assume options and correct answer are stored in the same table
                        new String[]{resultSet.getString("option1"), resultSet.getString("option2"), resultSet.getString("option3"), resultSet.getString("option4")},
                        resultSet.getString("correct_answer")
                );
                questions.add(question);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return questions;
    }

    @Override
    public void addQuestion(Question question) {
        String query = "INSERT INTO questions (question_text, quiz_id, option1, option2, option3, option4, correct_answer) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, question.getQuestionText());
            statement.setInt(2, question.getQuizId());
            statement.setString(3, question.getOptions()[0]);
            statement.setString(4, question.getOptions()[1]);
            statement.setString(5, question.getOptions()[2]);
            statement.setString(6, question.getOptions()[3]);
            statement.setString(7, question.getCorrectAnswer());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public Question getQuestionById(int id) {
        Question question = null;
        String query = "SELECT * FROM questions WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    question = new Question(
                            resultSet.getInt("id"),
                            resultSet.getString("question_text"),
                            resultSet.getInt("quiz_id"),
                            new String[]{resultSet.getString("option1"), resultSet.getString("option2"), resultSet.getString("option3"), resultSet.getString("option4")},
                            resultSet.getString("correct_answer")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return question;
    }

    @Override
    public void updateQuestion(Question question) {
        String query = "UPDATE questions SET question_text = ?, quiz_id = ?, option1 = ?, option2 = ?, option3 = ?, option4 = ?, correct_answer = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, question.getQuestionText());
            statement.setInt(2, question.getQuizId());
            statement.setString(3, question.getOptions()[0]);
            statement.setString(4, question.getOptions()[1]);
            statement.setString(5, question.getOptions()[2]);
            statement.setString(6, question.getOptions()[3]);
            statement.setString(7, question.getCorrectAnswer());
            statement.setInt(8, question.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void deleteQuestion(int id) {
        String query = "DELETE FROM questions WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public List<Question> getQuestionsByQuizId(int quizId) {
        List<Question> questions = new ArrayList<>();
        String query = "SELECT * FROM questions WHERE quiz_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, quizId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Question question = new Question(
                            resultSet.getInt("id"),
                            resultSet.getString("question_text"),
                            resultSet.getInt("quiz_id"),
                            new String[]{resultSet.getString("option1"), resultSet.getString("option2"), resultSet.getString("option3"), resultSet.getString("option4")},
                            resultSet.getString("correct_answer")
                    );
                    questions.add(question);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return questions;
    }
}
