package level1.model;

import java.io.*;
import java.util.Scanner;

public class Exercise5 {

    public static void serializeDeserialize(Scanner sc) {
        System.out.print("Enter name:");
        String name = sc.nextLine();

        int age = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter age: ");
            String input = sc.nextLine();
            try {
                age = Integer.parseInt(input);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid age.");
            }
        }


        e5_Person person = new e5_Person(name, age);

        // Create a portable file path
        String basePath = System.getProperty("1.5.JavaUtils.dir");
        String filePath = "resources" + File.separator + "person.ser";

        File file = new File(filePath);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs(); // Create path file if doesn't exist
        }

        // Serialization
        try (java.io.ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {oos.writeObject(person);
            System.out.println("Object serialized to " + file);
        } catch (IOException e) {
            System.out.println("Error with serialization: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // Deserialization
        try (java.io.ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            e5_Person loaded = (e5_Person) ois.readObject();
            System.out.println("Deserialized Object: Name = " + loaded.getName() + ", Age = " + loaded.getAge());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error with deserialization: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }
    }
}
