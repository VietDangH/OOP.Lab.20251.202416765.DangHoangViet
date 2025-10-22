package hust.soict.dsai.garbage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class NoGarbage {
    public static void main(String[] args) {
        String filename = "text.txt";
        long start = System.currentTimeMillis();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            StringBuffer content = new StringBuffer(); 
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
            System.out.println("File length: " + content.length());
        } catch (IOException e) {
            e.printStackTrace();
        }

        long end = System.currentTimeMillis();
        System.out.println("Time: " + (end - start) + " ms");
    }
}
