package FILEHandling;

import java.io.File;
import java.io.FileWriter; // 1. Import FileWriter
import java.io.IOException;

public class ques1 {
    public static void main(String[] args) {
        File f = new File("vikki.txt");
         
        try {
            // Check/Create the file
            if (f.createNewFile()) {
                System.out.println("File created successfully: " + f.getName());
            } else {
                System.out.println("File already exists." + f.getName());
            }

          
         
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}