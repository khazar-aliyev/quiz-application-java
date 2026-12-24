public class MultipleChoiceQuestion extends Question {
    private static final int POINTS = 10;
    public MultipleChoiceQuestion(String questionText, String correctAnswer) {
        super(questionText, correctAnswer, POINTS);
    }
    @Override
    public void displayQuestion() {
        System.out.println("Multiple Choice Question (" + getPoints() + " points)");
        System.out.println(getQuestionText());
    }
    @Override
    public boolean isValidAnswer(String answer) {
        String choice = answer.trim();
        return choice.equalsIgnoreCase("A") || choice.equalsIgnoreCase("B")
                || choice.equalsIgnoreCase("C") || choice.equalsIgnoreCase("D");
    }
    @Override
    public boolean checkAnswer(String answer) {
        return answer.trim().equalsIgnoreCase(getCorrectAnswer().trim());
    }
}
