package org.example;

import java.util.HashMap;
import java.util.Map;

public class FrequencyAnalyzer {

    public static void analyze(String text) {
        Map<Character, Integer> freq = new HashMap<>();

        int total = 0;

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                c = Character.toLowerCase(c);
                freq.put(c, freq.getOrDefault(c, 0) + 1);
                total++;
            }
        }

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            double percent = (entry.getValue() * 100.0) / total;
            System.out.printf("%c: %d (%.2f%%)%n",
                    entry.getKey(),
                    entry.getValue(),
                    percent);
        }
    }
}