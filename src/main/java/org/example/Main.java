package org.example;


public class Main {
    static void main() {
        while (true) {
            try {
                IO.println("1. Начать\n" +
                        "2. Выход");
                String input = IO.readln();
                if (input == null) {
                    return;
                }
                input = input.trim();
                switch (input) {
                    case "1" -> {
                        Game game = new Game();
                        game.start();
                    }
                    case "2" -> {
                        return;
                    }
                    default -> {
                        IO.println("Я не знаю такого действия!");
                        Thread.sleep(2000);
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

        }
    }
}
