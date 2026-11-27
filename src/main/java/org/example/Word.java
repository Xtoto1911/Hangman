package org.example;

import java.util.Arrays;
import java.util.Set;

public class Word {

    private final char[] word;

    public Word(String secretWord) {
        word = secretWord.toCharArray();
    }

    public String getMaskedWord(Set<Character> usedLetters) {
        StringBuilder sb = new StringBuilder();
        for (char c : word) {
            if (usedLetters.contains(c)) {
                sb.append(c);
            } else {
                sb.append("_");
            }
            sb.append(" ");
        }
        return sb.toString();
    }

    public boolean isFullyRevealed(Set<Character> usedLetters) {
        for (char c : word) {
            if (!usedLetters.contains(c)) {
                return false;
            }
        }
        return true;
    }

    public boolean isLetterInWord(Character letter) {
        for (char c : word) {
            if (c == letter) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return Arrays.toString(word);
    }
}
