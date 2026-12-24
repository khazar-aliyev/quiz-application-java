# Quiz Application (Java)

A general knowledge quiz in the console with three types of question.

| Type | Class | Points |
|---|---|---|
| True/False | `TrueFalseQuestion` | 5 |
| Multiple choice | `MultipleChoiceQuestion` | 10 |
| Short answer | `ShortAnswerQuestion` | 15 |

## How the code works

### `Question`
An abstract class with the text, correct answer and points that every question has. It declares three abstract methods that each subclass must write: `displayQuestion`, `isValidAnswer` and `checkAnswer`. It implements `Comparable<Question>`, so questions can be sorted by points.

### Question types
- `TrueFalseQuestion` accepts `True`, `T`, `False` or `F` and compares the first letter.
- `MultipleChoiceQuestion` accepts only A, B, C or D.
- `ShortAnswerQuestion` accepts any non-empty text and ignores upper and lower case.

### `QuestionBank`
Holds 40 questions as strings in the form `question;answer`. `getQuizQuestions` shuffles a copy, splits each string and creates the matching question object.

### `Quiz`
Sorts the questions by points, asks them one by one, repeats a question after invalid input, and records the score and the incorrect answers.

### `QuizApplication`
Contains `main`, the menu and the input checks.

## OOP concepts used

- **Abstraction**: `Question` defines what a question must do
- **Inheritance**: the three types extend `Question`
- **Polymorphism**: `Quiz` works with an `ArrayList<Question>` and never checks which type it has
- **Interface**: `Comparable` lets `Collections.sort` order the questions

## Run

```bash
javac *.java
java QuizApplication
```
