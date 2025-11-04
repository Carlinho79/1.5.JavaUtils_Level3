package level2.utils;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public class ConfigurableDirectorySaver {

    public static void saveDirectoryTreeFromConfig(String configFilePath) {
        Properties props = new Properties();

        try (FileReader reader = new FileReader(configFilePath)) {
            props.load(reader);

            String rootDir = props.getProperty("source.directory");
            String targetFile = System.getProperty("user.dir") + File.separator + props.getProperty("target.file");

            if (rootDir == null) {
                System.err.println("Missing configuration keys. Please check the config.properties file.");
                return;
            }

            File directory = new File(rootDir);
            if (!directory.exists() || !directory.isDirectory()) {
                System.err.println("Source directory does not exist or is not a directory: " + rootDir);
                return;
            }

            List<String> lines = new ArrayList<>();
            listFiles(directory, "", lines);

            writeToFile(lines, targetFile);

            System.out.println("Directory tree successfully saved to: " + targetFile);

        } catch (IOException e) {
            System.err.println("Error reading configuration file: " + e.getMessage());
            return;
        }
    }


    private static void listFiles(File dir, String indent, List<String> lines) {
        File[] files = dir.listFiles();
        if (files == null) return;
        Arrays.sort(files);

        for (File file : files) {
            lines.add(indent + (file.isDirectory() ? "[D] " : "[F] ") + file.getName());
            if (file.isDirectory()) {
                listFiles(file, indent + "    ", lines);
            }
        }
    }

    private static void writeToFile(List<String> lines, String targetFilePath) {
        File targetFile = new File(targetFilePath);
        if (targetFile.getParentFile() != null) {
            targetFile.getParentFile().mkdirs(); // Ensure parent directories exist
        }


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(targetFilePath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing to target file: " + e.getMessage());
        }
    }
}
