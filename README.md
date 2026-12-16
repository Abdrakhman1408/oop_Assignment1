# oop_Assignment1

# Petri Lab – OOP Assignment 1

## 1. About the Project

Petri Lab is a Java program that simulates microorganisms in a Petri dish. Microbes can eat, lose energy, grow, divide, and die. The PetriDish class stores microbes in an array and simulates time using ticks. The project demonstrates basic Object-Oriented Programming concepts.

## 2. How to Run

Requirements: Java 17 or newer.

Compile:
```bash
javac -d out src/*.java
```

Run Main:
```bash
java -cp out Main
```

Run Tests:
```bash
java -cp out PetriTests
```

## 3. Screenshots

### Main Output
![Main Output](docs/screenshots/main-output.png)

### Tests Output
![Tests Output](docs/screenshots/tests-output.png)

### UML Class Diagram
![Class Diagram](docs/classes.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**

These fields should not be changed directly because they are controlled by the program's rules.

**Why does tick() save before?**

It saves the original number of microbes so new daughters do not act during the same tick.

**One bug and how I fixed it:**

I had problems with the program logic. I checked the methods and corrected the code to make the program work properly.

## 5. AI Usage

ChatGPT was used to understand Java concepts, explain the assignment requirements, and help with code debugging.
