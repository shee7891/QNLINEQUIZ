package model;
public class Question {
    private int id;
    private String questionText;
    private int quizId;
    private String[] options;
    private String correctAnswer;

    public Question(int id, String questionText, int quizId, String[] options, String correctAnswer) {
        this.id = id;
        this.questionText = questionText;
        this.quizId = quizId;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public Question(int id, String questionText, String correctAnswer, int quizId, int optionCount) {
        this.id = id;
        this.questionText = questionText;
        this.quizId = quizId;
        this.correctAnswer = correctAnswer;
        this.options = new String[optionCount];
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public int getQuizId() {
        return quizId;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    public String[] getOptions() {
        return options;
    }

    public void setOptions(String[] options) {
        this.options = options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }
}