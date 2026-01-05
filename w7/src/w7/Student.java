package w7;

/**
 * Represents a student with a name and age.
 */

public class Student {
    private String name;
    private int age;

    /**
     * Creates a Student.
     * @param name student name
     * @param age student age
     */
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /** @return student name */
    public String getName() {
        return name;
    }

    /** @return student age */
    public int getAge() {
        return age;
    }
}
