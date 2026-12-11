# Java Hangman

A classic Hangman word-guessing game you play in the terminal, written in Java. Pick a category, then guess the hidden word one letter at a time before the hangman drawing is finished.

## Features

- Three word categories: Animals, Countries, and Programming
- ASCII drawing that updates with every wrong guess
- Tracks which letters you've already guessed
- Keeps score of wins and losses across rounds
- Handles bad input (numbers, repeated letters, multiple letters) without crashing

## How to run it

You need the Java JDK (version 11 or newer) installed.

```bash
cd src
javac *.java
java Main
```

## Example

```
  +---+
  |   |
  O   |
 /|   |
      |
      |
=========

Word:    j _ v _
Guessed: [j, v, e, t]
Guesses left: 3
Guess a letter: a
Yes! 'a' is in the word.
```

## How the code is organized

| File | What it does |
|---|---|
| `Main.java` | Runs the game loop, reads input, and prints the screen |
| `HangmanGame.java` | Keeps track of one round: the word, guesses, and win/loss |
| `WordBank.java` | Stores the words by category and picks one at random |
| `Drawing.java` | Holds the ASCII art for each stage of the hangman |

## What I learned

- Splitting a program into classes that each have one job
- Using an `enum` to represent the result of a guess
- Working with `char`, `String`, and `StringBuilder`
- Using `Random` to pick words
- Validating user input with `Scanner`

## Ideas for the future

- Load words from a text file so new words can be added easily
- Add difficulty levels (short vs. long words)
- Add a hint option that costs one guess
