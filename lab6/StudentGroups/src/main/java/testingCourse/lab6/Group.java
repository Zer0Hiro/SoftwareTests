package testingCourse.lab6;

import java.util.ArrayList;
import java.util.List;

public class Group {

    private final String name;
    private final List<Student> students = new ArrayList<>();

    public Group(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int size() {
        return students.size();
    }

    public boolean addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student must not be null");
        }
        if (contains(student)) {
            return false;
        }
        students.add(student);
        return true;
    }

    public boolean contains(Student student) {
        return students.contains(student);
    }

    public boolean deleteStudent(Student student) {
        return students.remove(student);
    }
}
