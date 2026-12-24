import java.util.Scanner;
public class QuizApplication {
    private static final int START_CHOICE = 1;
    private static final int EXIT_CHOICE = 2;
    private static final int MIN_QUESTIONS = 1;
    private static final int MAX_QUESTIONS = 40;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = 0;
        while (choice != EXIT_CHOICE) {
            displayMenu();
            choice = readInteger(input, "Enter your choice: ", START_CHOICE, EXIT_CHOICE);
            if (choice == START_CHOICE) {
                runQuiz(input);
            }
        }
        System.out.println("Thank you for playing!");
        input.close();
    }
    public static void displayMenu() {
        System.out.println("     GENERAL KNOWLEDGE QUIZ");
        System.out.println("1. Start a new quiz");
        System.out.println("2. Exit");
    }
    public static void runQuiz(Scanner input) {
        int numQuestions = readInteger(input, "How many questions would you like? ",
                MIN_QUESTIONS, MAX_QUESTIONS);
        Quiz quiz = new Quiz(numQuestions);
        quiz.startQuiz(input);
        quiz.displayResults();
        if (readYesNo(input, "\nReview incorrect answers? (Y/N): ")) {
            quiz.displayIncorrectQuestions();
        }
    }
    public static int readInteger(Scanner input, String prompt, int min, int max) {
        int number = 0;
        boolean isValid = false;
        while (!isValid) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                number = input.nextInt();
                isValid = number >= min && number <= max;
            }
            input.nextLine();
            if (!isValid) {
                System.out.println("Enter an integer between " + min + " and " + max + ".");
            }
        }
        return number;
    }
    public static boolean readYesNo(Scanner input, String prompt) {
        System.out.print(prompt);
        String response = input.nextLine().trim();
        while (!response.equalsIgnoreCase("Y") && !response.equalsIgnoreCase("N")) {
            System.out.println("Please enter Y or N.");
            System.out.print(prompt);
            response = input.nextLine().trim();
        }
        return response.equalsIgnoreCase("Y");
    }
}
