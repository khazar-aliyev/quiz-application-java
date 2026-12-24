import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Quiz {
    private ArrayList<Question> questions;
    private int score;
    private int correctCount;
    private int incorrectCount;
    private ArrayList<Question> incorrectQuestions;
    public Quiz(int numQuestions) {
        questions = QuestionBank.getQuizQuestions(numQuestions);
        score = 0;
        correctCount = 0;
        incorrectCount = 0;
        incorrectQuestions = new ArrayList<Question>();
        Collections.sort(questions);
    }
    public int getTotalPoints() {
        int totalPoints = 0;
        for (Question question : questions) {
            totalPoints += question.getPoints();
        }
        return totalPoints;
    }
    public int getScore() {
        return score;
    }
    public double getPercentage() {
        return 100.0 * score / getTotalPoints();
    }
    public void startQuiz(Scanner input) {
        int totalQuestions = questions.size();
        System.out.println("\nYour quiz contains " + totalQuestions + " questions.");
        System.out.println("Maximum possible points: " + getTotalPoints());
        for (int i = 0; i < totalQuestions; i++) {
            Question question = questions.get(i);
            System.out.println("\nQuestion " + (i + 1) + " of " + totalQuestions);
            question.displayQuestion();
            System.out.print("Enter your answer: ");
            String answer = input.nextLine();
            while (!question.isValidAnswer(answer)) {
                System.out.println("Invalid answer. Please try again.");
                System.out.print("Enter your answer: ");
                answer = input.nextLine();
            }
            if (question.checkAnswer(answer)) {
                score += question.getPoints();
                correctCount++;
                System.out.println("Correct! You earned " + question.getPoints() + " points.");
            } else {
                incorrectCount++;
                incorrectQuestions.add(question);
                System.out.println("Incorrect! The correct answer is " + question.getCorrectAnswer());
            }
            System.out.println("Current score: " + score);
        }
    }
    public void displayResults() {
        System.out.println("\nQUIZ RESULTS");
        System.out.println("Total questions: " + questions.size());
        System.out.println("Correct answers: " + correctCount);
        System.out.println("Incorrect answers: " + incorrectCount);
        System.out.println("Points earned: " + getScore());
        System.out.println("Maximum points: " + getTotalPoints());
        System.out.printf("Percentage: %.2f%%%n", getPercentage());
    }
    public void displayIncorrectQuestions() {
        if (incorrectQuestions.isEmpty()) {
            System.out.println("\nCongratulations! You answered every question correctly.");
        } else {
            System.out.println("\nINCORRECT QUESTIONS");
            for (Question question : incorrectQuestions) {
                question.displayQuestion();
                System.out.println("Correct answer: " + question.getCorrectAnswer());
                System.out.println();
            }
        }
    }
}
