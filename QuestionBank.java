import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class QuestionBank {
    private static final ArrayList<String> questionBank = new ArrayList<>(Arrays.asList(
        "Which city is located on two continents?\nA) Paris\nB) Istanbul\nC) Rome\nD) Madrid;B",
        "What is the largest planet in our solar system?;Jupiter",
        "True or False: The Great Wall of China is visible from the Moon with the naked eye.;False",
        "Which country is home to the ancient city of Petra?\nA) Egypt\nB) Greece\nC) Jordan\nD) India;C",
        "How many hearts does an octopus have?;3",
        "True or False: Sound travels faster in water than in air.;True",
        "In which year was the Republic of Türkiye founded?\nA) 1905\nB) 1919\nC) 1920\nD) 1923;D",
        "What is the capital of Australia?;Canberra",
        "Which country gave the Statue of Liberty to the United States?\nA) France\nB) Germany\nC) Italy\nD) Spain;A",
        "True or False: Humans and non-avian dinosaurs lived at the same time.;False",
        "What is the chemical symbol for gold?;Au",
        "Which animal is the fastest on land?\nA) Lion\nB) Cheetah\nC) Horse\nD) Leopard;B",
        "What is the name of the Turkish dish made with small dough dumplings, usually filled with meat and served with yogurt?;Manti",
        "True or False: Antarctica is the largest desert in the world.;True",
        "Which instrument typically has 88 keys?\nA) Guitar\nB) Violin\nC) Piano\nD) Trumpet;C",
        "How many players does a football team have on the field at the start of a standard match?;11",
        "Which country is most closely associated with modern sushi?\nA) China\nB) Thailand\nC) South Korea\nD) Japan;D",
        "True or False: Venus is hotter than Mercury.;True",
        "Who painted the Mona Lisa?;Leonardo da Vinci",
        "Which of these Turkish provinces is famous for its fairy chimneys?\nA) Nevsehir\nB) Izmir\nC) Bursa\nD) Edirne;A",
        "What is the largest ocean on Earth?;Pacific",
        "True or False: A lightning bolt can be hotter than the surface of the Sun.;True",
        "Which of these languages has the largest number of native speakers?\nA) English\nB) Mandarin Chinese\nC) Spanish\nD) Arabic;B",
        "What is the name of the wizarding school in Harry Potter?;Hogwarts",
        "Which country is home to the ancient Inca city of Machu Picchu?\nA) Mexico\nB) Brazil\nC) Peru\nD) Argentina;C",
        "True or False: Bats are completely blind.;False",
        "How many sides does a hexagon have?;6",
        "Which food is the main ingredient in hummus?\nA) Lentils\nB) Potatoes\nC) Rice\nD) Chickpeas;D",
        "What is the name of the galaxy that contains our solar system?;Milky Way",
        "True or False: The human heart has four chambers.;True",
        "Which scientist developed the theory of relativity?\nA) Albert Einstein\nB) Isaac Newton\nC) Marie Curie\nD) Galileo Galilei;A",
        "What is the name of the strait that separates the European and Asian sides of Istanbul?;Bosphorus",
        "Which of these animals is a mammal?\nA) Shark\nB) Dolphin\nC) Crocodile\nD) Penguin;B",
        "True or False: Mount Everest is located in Europe.;False",
        "What does the abbreviation AI stand for?;Artificial Intelligence",
        "Which ancient civilization built the pyramids of Giza?\nA) Romans\nB) Vikings\nC) Egyptians\nD) Aztecs;C",
        "What is the name of the first human to walk on the Moon?;Neil Armstrong",
        "True or False: An adult human normally has 300 bones.;False",
        "Which board game includes kings, queens, bishops and knights?\nA) Monopoly\nB) Backgammon\nC) Scrabble\nD) Chess;D",
        "What is the smallest prime number?;2"
    ));

    public static ArrayList<Question> getQuizQuestions(int num) {
        if (num < 1 || num > questionBank.size()) {
            return null;
        }
        ArrayList<String> shuffled = new ArrayList<>(questionBank);
        Collections.shuffle(shuffled);
        ArrayList<Question> questions = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            String[] parts = shuffled.get(i).split(";", 2);
            String text = parts[0];
            String answer = parts[1];
            if (text.startsWith("True or False:")) {
                questions.add(new TrueFalseQuestion(text, answer));
            } else if (text.contains("\nA)")) {
                questions.add(new MultipleChoiceQuestion(text, answer));
            } else {
                questions.add(new ShortAnswerQuestion(text, answer));
            }
        }
        return questions;
    }
}
