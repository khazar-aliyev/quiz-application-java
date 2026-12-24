public class ShortAnswerQuestion extends Question {
    private static final int POINTS = 15;
    public ShortAnswerQuestion(String questionText, String correctAnswer) {
        super(questionText, correctAnswer, POINTS);
    }
    @Override
    public void displayQuestion() {
        System.out.println("Short Answer Question (" + getPoints() + " points)");
        System.out.println(getQuestionText());
    }
    @Override
    public boolean isValidAnswer(String answer) {
        return !answer.trim().isEmpty();
    }
    @Override
    public boolean checkAnswer(String answer) {
        return answer.trim().equalsIgnoreCase(getCorrectAnswer().trim());
    }
}
