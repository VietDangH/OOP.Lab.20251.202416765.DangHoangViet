package hust.soict.dsai.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class NoGarbage {
    public static void main(String[] args) {
        String filename = "text.txt";
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        try {
            inputBytes = Files.readAllBytes(Paths.get(filename));
            startTime = System.currentTimeMillis();

            StringBuffer outputString = new StringBuffer();
            for (byte b : inputBytes) {
                outputString.append((char) b);
            }

            endTime = System.currentTimeMillis();
            System.out.println(endTime - startTime);

        } catch (IOException e) {
            
        }
    }
}
