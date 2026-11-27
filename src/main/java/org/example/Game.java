package org.example;

import java.util.HashSet;
import java.util.Set;

public class Game {

    private final Word word;

    private final ConsoleRenderer console;

    private final Set<Character> usedLetters;

    private final Hangman hangman;

    public Game() {
        console = new ConsoleRenderer();
        WordProvider wp = new ArrayWordProvider();
        word = new Word(wp.getRandomWord());
        hangman = new Hangman();
        usedLetters = new HashSet<>();
    }

    public void start() {
        while (true) {
            try {
                console.clearConsole();
                console.renderGame(
                        word.getMaskedWord(usedLetters),
                        hangman.getPicture(),
                        hangman.getMistakes()
                );

                if (isGameEnd()) {
                    break;
                }
                Character input = console.readLetter();
                processGuess(input);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void processGuess(Character input) throws InterruptedException {
        if (input == null) {
            console.renderMessage("Неверный формат ввода");
            Thread.sleep(2000);
            return;
        }

        if (usedLetters.contains(input)) {
            console.renderMessage("Повторный ввод");
            Thread.sleep(2000);
            return;
        }

        if (!word.isLetterInWord(input)) {
            hangman.addMistakes();
        }
        usedLetters.add(input);

    }

    private boolean isGameEnd() {
        if (isVictory()) {
            console.renderVictory();
            return true;
        }
        if (hangman.isDead()) {
            console.renderDefeat(String.valueOf(word));
            return true;
        }
        return false;
    }

    private boolean isVictory() {
        return word.isFullyRevealed(usedLetters);
    }
}
