package org.example;


public class Main {
    public static void main(String[] args) {
        String path = "input.txt";
        int shift = 3;

        // 1. Чтение файла
        String text = FileService.readFile(path);
        System.out.println("Исходный текст:");
        System.out.println(text);

        // 2. Шифрование
        String encrypted = CaesarCipher.encrypt(text, shift);
        System.out.println("\nЗашифрованный текст:");
        System.out.println(encrypted);

        // 3. Частотный анализ исходного текста
        System.out.println("\nЧастотный анализ исходного текста:");
        FrequencyAnalyzer.analyze(text);

        // 4. Частотный анализ зашифрованного текста
        System.out.println("\nЧастотный анализ шифротекста:");
        FrequencyAnalyzer.analyze(encrypted);
    }
}