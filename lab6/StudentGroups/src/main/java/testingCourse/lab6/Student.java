package testingCourse.lab6;

public class Student {

    private final int id;
    private final String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Student student && id == student.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
