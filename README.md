# Number Guessing Game – Java Internship Task 1

**Organisation:** Ascent Labs  
**Domain:** Java Development  
**Task:** Task 1 – First Lines of Code  
**Project:** Number Guessing Game

## About the Project
The Number Guessing Game is a beginner-friendly Java console application in which the computer generates a random number and the player tries to guess it.
The application provides hints such as Too High and Too Low until the player guesses the correct number. It also displays the total number of attempts.

## Features
- Random number generation.
- Three difficulty levels: Easy, Medium and Hard.
- Too High and Too Low hints.
- Displays the total number of attempts.
- Handles invalid and non-numeric inputs.
- Play Again option.
- Best score tracking during the current session.
- Input range validation.

## Technologies Used
- Java 21
- IntelliJ IDEA
- Java Scanner
- Java Random

## Concepts Learned
- Variables and data types.
- Conditional statements (if-else).
- Loops (while).
- User input using Scanner.
- Random number generation.
- Methods and code organisation.
- Input validation.

## Project Structure
```text
AscentLabs_Java_Task1/
│
├── src/
│   └── Main.java
│
├── screenshots/
├── README.md
├── REFLECTION.md
└── sample-run.txt
```

## How to Run the Project

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java JDK 21 is configured.
4. Open `src/Main.java`.
5. Run the `Main` class.
6. Select a difficulty level and start guessing!

Alternatively, compile and run using the terminal:

```bash
javac -d out src/Main.java
java -cp out Main
```

## Sample Output

```text
________________________
| NUMBER GUESSING GAME |
________________________

Welcome to the Number Guessing Game!
Guess the secret number and test your luck!

Select Difficulty Level:
1. Easy   (1 - 50)
2. Medium (1 - 100)
3. Hard   (1 - 200)

Choose difficulty: 2

I have selected a number between 1 and 100.
Try to guess the number!

Enter your guess: 75
Too High! Try a smaller number.

Enter your guess: 25
Too Low! Try a larger number.

Enter your guess: 50

Congratulations! You guessed correctly!
The secret number was: 50
Total attempts: 3
New Best Score!
```

## Learning Outcome

Through this project, I learned how to develop a Java console application using random number generation, loops, conditional statements and user input.
I also learned how to validate user input, organise code using methods and implement additional features such as difficulty levels and score tracking.

## Internship

Completed as part of the Java Development Internship at Ascent Labs.

**Hashtags:** #AscentLabs #JavaDevelopment #JavaProgramming #LearningJava