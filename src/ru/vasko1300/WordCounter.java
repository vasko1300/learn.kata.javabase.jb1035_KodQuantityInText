package ru.vasko1300;

public class WordCounter {
    static void main(String[] args) {
        String word = "Код";
        String text = "Код - код - код — и день пролетел,\n" +
                "Код - код - код — и ночь не заметил,\n" +
                "Код - код - код — багов стало чуть меньше,\n" +
                "Код - код - код — и опять всё не так,\n" +
                "Код - код - код… но без него скучно.";
        System.out.println("Слово «" + word + "» встречается - " + quantity (text, word) + " раз");
    }
    public static int quantity(String text, String word) {
        text = text.toLowerCase();
        word = word.toLowerCase();

        int count = 0;
        int position = text.indexOf(word);

        while (position != -1) {
            char charBefore = position == 0 ? '.' : text.charAt(position - 1);
            char charAfter = position == text.length() - word.length() ? '.' : text.charAt(position + word.length());

            boolean isStartValid = (!Character.isLetter(charBefore) && !Character.isDigit(charBefore));
            boolean isEndValid = (!Character.isLetter(charAfter) && !Character.isDigit(charAfter));

            if (isStartValid && isEndValid) {
                count++;
            }
            position = text.indexOf(word, position + 1);
        }
        return count;
    }
}
