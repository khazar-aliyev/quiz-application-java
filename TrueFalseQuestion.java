public class TrueFalseQuestion extends Question {
    private static final int POINTS = 5;
    public TrueFalseQuestion(String questionText, String correctAnswer) {
        super(questionText, correctAnswer, POINTS);
    }
    @Override
    public void displayQuestion() {
        System.out.println("True/False Question (" + getPoints() + " points)");
        System.out.println(getQuestionText());
    }
    @Override
    public boolean isValidAnswer(String answer) {
        String response = answer.trim();
        return response.equalsIgnoreCase("True") || response.equalsIgnoreCase("T")
                || response.equalsIgnoreCase("False") || response.equalsIgnoreCase("F");
    }
    @Override
    public boolean checkAnswer(String answer) {
        String responseLetter = answer.trim().substring(0, 1);
        String correctLetter = getCorrectAnswer().trim().substring(0, 1);
        return responseLetter.equalsIgnoreCase(correctLetter);
    }
}
