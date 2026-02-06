# Guessing App

## Overview

The **Guessing App** is a Java console-based learning project that teaches core Java concepts through an incremental, use-case driven approach. Starting from a simple number-guessing game initialization, the project evolves to include input validation, hint generation, result storage, error handling, and replay support.

This repository is organized as a sequence of **Use Cases (UCs)** — each implemented on its own feature branch — which helps learners refactor and improve the code step-by-step while practicing good design and Git workflows.

---

## Learning Objectives

* Understand Java basics: primitive types, I/O, control flow
* Work with `Scanner` for input and `Random` for generation
* Implement exception handling and input validation
* Practice modular design and OOP (classes, encapsulation)
* Use file I/O (store game results) and learn basics of persistence
* Apply iterative development using Git feature branches

---

## Use Case Progression

### UC1 – Game Initialization

* Generate a random target number within a configurable range
* Initialize maximum attempts and hint counters
* Store game configuration in a dedicated class or object
* Display welcome message and rules

Focus: Controlled setup, constructors, constants, encapsulation


### UC2 – User Guess Submission

* Accept and validate numeric guesses via `Scanner`
* Compare guesses to target and provide higher/lower feedback
* Track attempts and end conditions

Focus: Input handling, loops, validation, and control flow


### UC3 – Hint Generation

* Provide contextual hints (even/odd, narrower range, divisibility)
* Limit the number of hints and avoid revealing the exact number
* Keep hint logic isolated in a HintService or helper class

Focus: Encapsulated logic, arithmetic checks, user engagement


### UC4 – Error Handling & Validation

* Use `try-catch` to handle non-numeric inputs and unexpected errors
* Validate range of guesses and show user-friendly messages
* Log or count invalid attempts for monitoring

Focus: Robustness, custom exceptions (optional), graceful UX


### UC5 – Game Result Storage (File / Database)

* Persist game results (player name, attempts, win/loss, timestamp)
* Support file-based storage (e.g., `data/game_results.txt`) and scaffold for JDBC if desired
* Retrieve and display past game records

Focus: File I/O (BufferedWriter/BufferedReader), basic persistence


### UC6 – Game Restart & Exit

* Allow the player to restart or exit after a round
* Reset in-memory game state and close resources properly
* Present final summary and graceful shutdown

Focus: Program lifecycle, resource cleanup, replay support

---

## Project Structure

```
guessing_app/
├── src/
│   ├── data/
│   │   └── game_results.txt         # persistent results (created at runtime)
│   ├── GuessingApp/
│   │   └── GuessingApp.java         # main application / package
│   ├── module-info.java             # if using Java modules
├── .gitignore
├── README.md

```

> Note: The `data/game_results.txt` file may be created at runtime; keep `data/` in `.gitignore` if you don't want runtime files committed.

---

## Technologies Used

* Java (JDK 8+ / Java 11+ recommended)
* Git & GitHub
* Console I/O (`Scanner`), `java.util.Random`
* File I/O (BufferedReader/BufferedWriter)
* Optional: JDBC for database storage

---

## How to Run

1. Clone the repository

```bash
git clone <repository-url>
cd guessing_app
```

2. Build / compile

```bash
# from src/ (or use your IDE project setup)
javac -d out $(find . -name "*.java")
```

3. Run

```bash
# assuming compiled classes in out/
java -cp out GuessingApp.GuessingApp
```

Or open the project in IntelliJ/Eclipse and run `GuessingApp.java` from the `GuessingApp` package.

---

## Git Branches & Workflow

* `main` – stable production-ready code
* `dev` – Folder Skeleton
* `feature/UC1-GameInitialize` – implement game initialization
* `feature/UC2-UserGuess` – user input and guess handling
* `feature/UC3-HintGenerate` – hint generation logic
* `feature/UC4-ErrorHandling` – input validation and exception handling
* `feature/UC5-GameResultStorage` – file/db persistence of results
* `feature/UC6-GameRestart` – restart/exit and lifecycle handling

Sample Git commands:

```bash
git checkout -b feature/UC3-HintGenerate
git add .
git commit -m "[YourName] Added: UC3 - Hint generation service"
git push origin feature/UC3-HintGenerate
```

---

## Key Concepts Covered

* Random number generation and constants
* Input validation and exception handling
* Looping constructs and state tracking
* Modular code organization and single-responsibility classes
* File persistence and basic data serialization
* Git branching strategy and incremental development

---

## Author

E Bharti Patra
---


