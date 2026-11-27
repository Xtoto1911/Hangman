package org.example;

public class ConsoleRenderer {

    public void renderGame(String maskedWord, String hangmanPicture, int mistakes) {
        IO.println("Количество попыток: " + mistakes);
        IO.println(hangmanPicture);
        IO.println(maskedWord);
    }

    public void renderVictory() {
        IO.println("====== ПОБЕДА! ======");
    }

    public void renderDefeat(String secretWord) {
        IO.println("====== ПОРАЖЕНИЕ! ======");
        IO.println("Ответ:" + secretWord);
    }

    public void renderMessage(String message) {
        IO.println(message);
    }

    public Character readLetter() {
        String input;
        do {
            input = IO.readln("Введите букву:");
        }while (input == null);

        if (input.length() == 1 && isRussianLanguage(input.charAt(0))) {
            return input.charAt(0);
        }
        return null;
    }

    private boolean isRussianLanguage(char input) {
        return (input >= 'а' && input <= 'я') || input == 'ё';
    }

    public void clearConsole() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
