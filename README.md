# Java Basics

A school project: small console exercises in plain Java covering user input, arithmetic, data types and a fraction calculator.

![Java](https://img.shields.io/badge/Java-14%2B-ED8B00?logo=openjdk&logoColor=white)
![Console](https://img.shields.io/badge/App-Console-4D4D4D)

![Terminal showing the Greeting, Calculator1 and Vabavalik exercises being compiled and run](docs/screenshots/console-exercises.png)

## Screenshots

![Terminal session of the fraction calculator adding 3/4 and 1 3/4](docs/screenshots/fraction-calculator.png)

The fraction calculator (`Calculator.java`, in Estonian). It accepts fractions like `3/4`, mixed numbers like `1 3/4` and whole numbers, and prints the result as a mixed number and as a decimal.

![Terminal output of the data types demo](docs/screenshots/data-types.png)

The data types demo from `HelloWorld-bak.java`, printing values of each primitive type.

## Exercises

| File | What it does |
| --- | --- |
| `Greeting.java` | Asks for a name and prints a greeting (English) |
| `Vabavalik.java` | The same idea in Estonian |
| `Calculator1.java` | Calculator for two numbers with `+`, `-`, `*` and `/`, including a division by zero check |
| `Calculator.java` | Fraction calculator with a `Fraction` class, loops until you type `exit` (Estonian) |
| `HelloWorld-bak.java` | Prints variables of the primitive data types and a casting example |
| `HelloWorld.java` | The same data types demo for the browser: it uses TeaVM (`@JSBody`) to log to the console, so it needs TeaVM and does not compile with plain `javac` |
| `Fraction.java` | Empty file, the `Fraction` class lives in `Calculator.java` |

## Running It

You need a JDK, version 14 or newer (the fraction calculator uses a switch expression).

```bash
javac Greeting.java Calculator1.java Calculator.java Vabavalik.java
java Greeting
java Calculator1
java Calculator
java Vabavalik
```

The data types demo has a class called `HelloWorld` inside `HelloWorld-bak.java`:

```bash
javac HelloWorld-bak.java
java HelloWorld
```
