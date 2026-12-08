package testingCourse.lab6;

/**
 * A student, identified by id. Two students with the same id are equal,
 * which is how a group detects that a student is already in it.
 */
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
