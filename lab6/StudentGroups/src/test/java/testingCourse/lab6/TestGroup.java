package testingCourse.lab6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TestGroup {

    @Test
    void test_createGroup() {
        Group group = new Group("SE-101");

        assertEquals("SE-101", group.getName());
        assertEquals(0, group.size());
    }

    @Test
    void test_addStudent() {
        Group group = new Group("SE-101");
        Student student = new Student(1, "Dana");

        group.addStudent(student);

        assertTrue(group.contains(student));
        assertEquals(1, group.size());
    }

    @Test
    void test_addExistingStudent() {
        Group group = new Group("SE-101");
        group.addStudent(new Student(1, "Dana"));

        boolean added = group.addStudent(new Student(1, "Dana"));

        assertFalse(added);
        assertEquals(1, group.size());
    }

    @Test
    void test_deleteStudent() {
        Group group = new Group("SE-101");
        Student student = new Student(1, "Dana");
        group.addStudent(student);

        group.deleteStudent(student);

        assertFalse(group.contains(student));
        assertEquals(0, group.size());
    }

    @Test
    void test_deleteMissingStudent() {
        Group group = new Group("SE-101");
        group.addStudent(new Student(1, "Dana"));

        boolean deleted = group.deleteStudent(new Student(2, "Omer"));

        assertFalse(deleted);
        assertEquals(1, group.size());
    }

    @Test
    void test_addNullStudent() {
        Group group = new Group("SE-101");

        assertThrows(IllegalArgumentException.class, () -> group.addStudent(null));
        assertEquals(0, group.size());
    }
}
