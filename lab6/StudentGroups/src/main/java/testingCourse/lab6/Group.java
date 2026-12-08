package testingCourse.lab6;

import java.util.ArrayList;
import java.util.List;

/**
 * A named group of students. A student can be in a group only once.
 */
public class Group {

    private final String name;
    private final List<Student> students = new ArrayList<>();

    public Group(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /** @return how many students are in the group */
    public int size() {
        return students.size();
    }

    /**
     * Adds a student unless a student with the same id is already in the group.
     *
     * @return true if the student was added, false if already present
     * @throws IllegalArgumentException if student is null
     */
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

    /** @return true if a student with the same id is in the group */
    public boolean contains(Student student) {
        return students.contains(student);
    }

    /**
     * Removes the student with the same id, if present.
     *
     * @return true if a student was removed, false if none matched
     */
    public boolean deleteStudent(Student student) {
        return students.remove(student);
    }
}
