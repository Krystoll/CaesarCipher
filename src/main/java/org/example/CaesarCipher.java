package org.example;

public class CaesarCipher {

    private static final String ENG_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String ENG_UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String RUS_LOWER = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String RUS_UPPER = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";

    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {

            if (ENG_LOWER.indexOf(c) != -1) {
                int idx = (ENG_LOWER.indexOf(c) + shift) % 26;
                result.append(ENG_LOWER.charAt(idx));
            } else if (ENG_UPPER.indexOf(c) != -1) {
                int idx = (ENG_UPPER.indexOf(c) + shift) % 26;
                result.append(ENG_UPPER.charAt(idx));
            } else if (RUS_LOWER.indexOf(c) != -1) {
                int idx = (RUS_LOWER.indexOf(c) + shift) % 33;
                result.append(RUS_LOWER.charAt(idx));
            } else if (RUS_UPPER.indexOf(c) != -1) {
                int idx = (RUS_UPPER.indexOf(c) + shift) % 33;
                result.append(RUS_UPPER.charAt(idx));
            } else {
                result.append(c); // пробелы и знаки оставляем
            }
        }

        return result.toString();
    }

    // Расшифровка
    public static String decrypt(String text, int shift) {
        return encrypt(text, getReverseShift(text, shift));
    }

    private static int getReverseShift(String text, int shift) {
        return shift;
    }
}
