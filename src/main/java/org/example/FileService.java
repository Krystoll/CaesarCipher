package org.example;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class FileService {
    public static String readFile(String path) {
        try {
            return new String(Files.readAllBytes(Paths.get(path)));
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла");
            return "";
        }
    }
}
