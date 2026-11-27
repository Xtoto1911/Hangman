package org.example;

import java.util.Random;

public class ArrayWordProvider implements WordProvider {

    private final String[] words = {"привет", "пока", "абоба"};


    @Override
    public String getRandomWord() {
        Random rnd = new Random();
        return words[rnd.nextInt(words.length)];
    }
}
