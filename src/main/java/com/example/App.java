package com.example;

import java.io.*;
import org.apache.commons.io.*;
import com.google.common.collect.*;

public class App {

    public static void main(String[] args) {

        ImmutableList<String> fruits =
                ImmutableList.of("Apple", "Banana", "Cherry");

        System.out.println(fruits);

        File sourceFile = new File("source.txt");

        File destFile = new File("destination.txt");

        try {

            FileUtils.copyFile(sourceFile, destFile);

            System.out.println("File copied successfully!");

        } catch (IOException e) {

            System.err.println("Error occurred while copying file: "
                    + e.getMessage());
        }
    }
}
