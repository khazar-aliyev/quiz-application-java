public abstract class Question implements Comparable<Question> {
    private String questionText;
    private String correctAnswer;
    private int points;
    public Question(String questionText, String correctAnswer, int points) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        this.points = points;
    }
    public String getQuestionText() {
        return questionText;
    }
    public String getCorrectAnswer() {
        return correctAnswer;
    }
    public int getPoints() {
        return points;
    }
    public abstract void displayQuestion();
    public abstract boolean isValidAnswer(String answer);
    public abstract boolean checkAnswer(String answer);
    @Override
    public int compareTo(Question other) {
        return this.points - other.points;
    }
}
