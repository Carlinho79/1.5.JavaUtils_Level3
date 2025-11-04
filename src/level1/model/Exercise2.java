package level1.model;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class Exercise2 {

    public static void listDirectoryTree(Scanner sc) {
        System.out.println("Enter the root directory path:");
        String path = sc.nextLine();

        File rootDir = new File(path);
        if (!rootDir.isDirectory() || !rootDir.exists()) {
            System.out.println("Invalid directory path.");
            return;
        }

        printDirectoryTree(rootDir, 0);

    }

    private static void printDirectoryTree(File dir, int level) {
        File[] files = dir.listFiles();
        if (files == null) return;

        Arrays.sort(files);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        for (File file : files) {
            String type = file.isDirectory() ? "D" : "F";
            String lastMod = sdf.format(new Date(file.lastModified()));
            System.out.printf("%s%s %s - %s%n", "  ".repeat(level), type, file.getName(), lastMod);

            if (file.isDirectory()) {
                printDirectoryTree(file, level + 1);
            }
        }
    }
}
