package org.example;

public class Hangman {
    private int mistakes;

    private static final int MAX_MISTAKES = HangmanState.values().length - 1;

    public void addMistakes() {
        if (mistakes < MAX_MISTAKES) {
            mistakes++;
        }
    }

    public int getMistakes() {
        return mistakes;
    }

    public boolean isDead() {
        return mistakes >= MAX_MISTAKES;
    }

    public String getPicture() {
        return HangmanState.values()[mistakes].getPicture();
    }

}
