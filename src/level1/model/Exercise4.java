package level1.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Exercise4 {

    public static void readPrintTxt(Scanner sc) {
        System.out.println("Enter the .txt file path to read: ");
        String filePath = sc.nextLine();


        try (java.io.BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("\n---- Contents of the file ----");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("---- End of file ----");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }
}
