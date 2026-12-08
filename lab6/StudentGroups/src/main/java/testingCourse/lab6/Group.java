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

    public void addStudent(Student student) {
        students.add(student);
    }

    public boolean contains(Student student) {
        return students.contains(student);
    }
}
