//package FILEHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException; // Use IOException to cover all bases

public class ques4 {
    public static void main(String[] args) {
        // Try-with-resources automatically closes the reader
        try (BufferedReader nn = new BufferedReader(new FileReader("vikki.txt"))) {
            String line;
            while ((line = nn.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            // This catches BOTH FileNotFoundException and general read errors
            System.out.println("Could not read the file.");
            e.printStackTrace();
        }
    }
}