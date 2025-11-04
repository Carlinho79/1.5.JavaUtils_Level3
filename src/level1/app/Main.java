package level1.app;

import level1.model.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\n=== DEMO JAVA UTILS ===");
            System.out.println("1. List directory alphabetically");
            System.out.println("2. List directory tree");
            System.out.println("3. Save directory tree to TXT file");
            System.out.println("4. Read and print a TXT file");
            System.out.println("5. Serialize and deserialize an object");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String input = sc.nextLine().trim();
            int option;

            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number (0 - 5).");
                continue;
            }

            try {
                switch (option) {
                    case 1 -> Exercise1.listDirectoryAlphabetically(sc);
                    case 2 -> Exercise2.listDirectoryTree(sc);
                    case 3 -> Exercise3.saveDirectoryTreeToTxt(sc);
                    case 4 -> Exercise4.readPrintTxt(sc);
                    case 5 -> Exercise5.serializeDeserialize(sc);
                    case 0 -> {
                        System.out.println("Exiting program. Goodbye");
                        running = false;
                        sc.close();
                    }
                    default -> System.out.println("Invalid option. Please try again");
                }
            } catch (Exception e) {
                System.out.println("Error:" + e.getClass().getSimpleName() + " - " + e.getMessage());
            }
        }
    }
}

