package hust.soict.dsai.garbage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GarbageFileGenerator {
    public static void main(String[] args) {
        String filename = "text.txt";
        int numberOfLines = 1000;  
        int lineLength = 100;      

        Random random = new Random();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            long startTime = System.currentTimeMillis();

            for (int i = 0; i < numberOfLines; i++) {
                StringBuilder line = new StringBuilder();
                for (int j = 0; j < lineLength; j++) {
                    char c = 'A';
                    line.append(c);
                }
                writer.write(line.toString());
                writer.newLine();
            }

            long endTime = System.currentTimeMillis();
            System.out.println("Garbage file generated successfully!");

        } catch (IOException e) {
            
        }
    }
}
