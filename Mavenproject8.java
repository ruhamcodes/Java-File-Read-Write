package com.mycompany.mavenproject8;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Mavenproject8 {

    public static void main(String[] args) {

        Path filePath = Path.of("myfile.txt");

        String contentToWrite = "Hello Java";

        try {

            // 1. Write text to file
            Files.writeString(filePath, contentToWrite);

            System.out.println("Successfully wrote to the file.");

            // 2. Read text from file
            String contentRead = Files.readString(filePath);

            System.out.println("Content read from file:");

            System.out.println(contentRead);

        } catch (IOException e) {

            System.err.println("An error occurred: " + e.getMessage());

        }
    }
}

    

