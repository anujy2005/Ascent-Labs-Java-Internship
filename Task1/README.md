# Number Guessing Game

## About the Project

This is a simple Java-based guessing game. The program generates a random number between 1 and 100, and the player has to guess that number. After each guess, the program tells the player whether the guess is too high or too low. The game continues until the correct number is guessed.

## Features

* Generates a random number between 1 and 100.
* Shows "Too High", "Too Low" or "Correct" after each guess.
* Displays the total number of attempts.
* Checks user input, so letters and numbers outside 1-100 are rejected (and not counted as attempts).
* Optional test mode: pass a number when running (for example `42`) to fix the secret number.

## Concepts Used

* Java `Random` class
* `Scanner` for user input
* Loops and conditional statements
* Input validation with `try/catch`

## How to Run

**VS Code** (Extension Pack for Java installed)

1. Open the repository folder in VS Code.
2. Open `Task1/NumberGuessingGame.java`.
3. Click the **Run** button above the `main()` method.
4. Type the inputs in the terminal.

**PowerShell** (inside the repository folder)

```powershell
javac -d out Task1\NumberGuessingGame.java
java -cp out Task1.NumberGuessingGame 42
```

(The optional number `42` fixes the secret number for testing. Remove it to play with a random number.)

## Language and Tool

* Java (written for JDK 8 or newer)
* VS Code / PowerShell




