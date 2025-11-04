package level1.model;

import java.io.Serializable;

public class e5_Person implements Serializable {
    private String name;
    private int age;

    public e5_Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
