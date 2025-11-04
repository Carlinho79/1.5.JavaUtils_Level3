package level1.model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Exercise3 {

    public static void saveDirectoryTreeToTxt(Scanner sc) {
        System.out.print("Enter the root directory path: ");
        String inputPath = sc.nextLine();
        System.out.print("Enter the output TXT file path: ");
        String outputPath = sc.nextLine();
        File file = new File(outputPath + File.separator + "tree.txt");
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs(); // Create path file if doesn't exist
        }


        File rootDir = new File(inputPath);
        if (!rootDir.isDirectory() || !rootDir.exists()) {
            System.out.println("Invalid directory path.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writeDirectory(rootDir, 0, writer);
            System.out.println("Directory tree saved to: " + file);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getClass().getSimpleName() + " - "  + e.getMessage());
        }
    }

    private static void writeDirectory(File dir, int level, BufferedWriter writer) throws IOException {

        File[] files = dir.listFiles();
        if (files == null) return;

        java.util.Arrays.sort(files);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        for (File file : files) {
            String type = file.isDirectory() ? "D" : "F";
            String lastMod = sdf.format(file.lastModified());
            writer.write(" ".repeat(level * 2) + type + " " + file.getName() + " - " + lastMod);
            writer.newLine();

            if (file.isDirectory()) {
                writeDirectory(file, level + 1, writer);
            }
        }
    }
}
