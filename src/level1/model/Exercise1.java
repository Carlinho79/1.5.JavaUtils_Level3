package level1.model;

import java.io.File;
import java.util.Scanner;

public class Exercise1 {

    public static void listDirectoryAlphabetically(Scanner sc) {
        System.out.println("Enter directory path:");
        String path = sc.nextLine();

        File directory = new File(path);
        if (!directory.isDirectory() || !directory.exists()) {
            System.out.println("Invalid directory path.");
            return;
        }

        File[] files = directory.listFiles();
        if (files != null) {
            java.util.Arrays.sort(files);
            for (File file : files) {
                System.out.println(file.getName());
            }
        } else {
            System.out.println("Directory is empty or cannot be read.");
        }
    }
}
