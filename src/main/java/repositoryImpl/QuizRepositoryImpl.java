package repositoryImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import repository.QuizRepository;
import model.Quiz;

public class QuizRepositoryImpl implements QuizRepository {
    private Connection connection;

    public QuizRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Quiz> getAllQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        String query = "SELECT * FROM quizzes";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Quiz quiz = new Quiz(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("category_id")
                );
                quizzes.add(quiz);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return quizzes;
    }

    @Override
    public void addQuiz(Quiz quiz) {
        String query = "INSERT INTO quizzes (name, category_id) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, quiz.getName());
            statement.setInt(2, quiz.getCategoryId());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public Quiz getQuizById(int id) {
        Quiz quiz = null;
        String query = "SELECT * FROM quizzes WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    quiz = new Quiz(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getInt("category_id")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return quiz;
    }

    @Override
    public void updateQuiz(Quiz quiz) {
        String query = "UPDATE quizzes SET name = ?, category_id = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, quiz.getName());
            statement.setInt(2, quiz.getCategoryId());
            statement.setInt(3, quiz.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void deleteQuiz(int id) {
        String query = "DELETE FROM quizzes WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public List<Quiz> getQuizzesByCategoryId(int categoryId) {
        List<Quiz> quizzes = new ArrayList<>();
        String query = "SELECT * FROM quizzes WHERE category_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, categoryId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Quiz quiz = new Quiz(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getInt("category_id")
                    );
                    quizzes.add(quiz);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return quizzes;
    }
}

