package hust.soict.dsai.garbage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class GarbageDataGenerator {
    public static void main(String[] args) {
        String filename = "text.txt"; // file đầu ra
        int lines = 100000; // số dòng muốn ghi (tăng lên để có file lớn hơn)
        int lineLength = 100; // độ dài mỗi dòng (số ký tự)

        Random random = new Random();

        System.out.println("Generating file " + filename + " ...");
        long start = System.currentTimeMillis();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (int i = 0; i < lines; i++) {
                StringBuilder line = new StringBuilder(lineLength);
                for (int j = 0; j < lineLength; j++) {
                    // Sinh ký tự ngẫu nhiên từ 'A' đến 'Z'
                    char c = (char) ('A' + random.nextInt(26));
                    line.append(c);
                }
                writer.write(line.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        long end = System.currentTimeMillis();
        System.out.println("Done! Time: " + (end - start) + " ms");
        System.out.println("File created: " + filename);
    }
}
