package org.example;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws InterruptedException {
        boolean isRunning = true;
        while (isRunning) {
            clearConsole();
            IO.println("1. Начать\n" +
                    "2. Выход");
            String input = IO.readln();
            if (input == null) {
                return;
            }
            input = input.trim().toLowerCase();
            switch (input) {
                case "1" -> game();
                case "2" -> isRunning = false;
                default -> {
                    IO.println("Я не знаю такого действия!");
                    Thread.sleep(2000);
                }
            }
        }
    }

    static String[] words = {"привет", "пока", "абоба"};

    /// Слова только на русском, на других языках не считаем за ошибку
    /// Повтор ошибок не считаем
    /// Только 1 буква
    static void game() throws InterruptedException {
        Random rnd = new Random();
        char[] word = words[rnd.nextInt(words.length)].toCharArray();
        Set<Character> answers = new HashSet<>();
        int mistake = 0;
        boolean isGameRunning = true;
        while (isGameRunning) {
            clearConsole();
            IO.println(Hangman.values()[mistake].getPicture());
            IO.println(getHiddenWord(word, answers));

            if (isWordGuessed(word, answers)) {
                IO.println("Ты выигрыл");
                IO.println("Загаданное слово: " + new String(word));
                isGameRunning = false;
                Thread.sleep(1000);
                continue;
            }

            if (mistake >= 6) {
                IO.println("Ты проиграл :(");
                IO.println("Загаданное слово: " + new String(word));
                isGameRunning = false;
                Thread.sleep(1000);
                continue;
            }

            String input = IO.readln();
            if (input == null) {
                continue;
            }

            input = input.trim().toLowerCase();
            if (input.length() > 1) {
                IO.println("Нельзя вводить больше 1 буквы");
                Thread.sleep(1000);
                continue;
            }

            char inputCh = input.toCharArray()[0];
            if (!(inputCh >= 'а' && inputCh <= 'я') && inputCh != 'ё') {
                IO.println("Только русские буквы");
                Thread.sleep(1000);
                continue;
            }

            if (answers.contains(inputCh)) {
                IO.println("Эту букву вы уже использовали");
                Thread.sleep(1000);
                continue;
            }

            for (int i = 0; i < word.length; i++) {
                if (word[i] == inputCh) {
                    answers.add(inputCh);
                    break;
                } else if (i == word.length - 1) {
                    answers.add(inputCh);
                    mistake++;
                }
            }

        }

    }

    static boolean isWordGuessed(char[] word, Set<Character> answers) {
        for (int i = 0; i < word.length; i++) {
            if (!answers.contains(word[i])) {
                return false;
            }
        }
        return true;
    }

    static String getHiddenWord(char[] word, Set<Character> answers) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < word.length; i++) {
            if (answers.contains(word[i])) {
                sb.append(word[i] + " ");
            } else {
                sb.append("_ ");
            }
        }
        return sb.toString();
    }

    static void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
