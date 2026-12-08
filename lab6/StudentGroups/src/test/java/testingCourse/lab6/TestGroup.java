package testingCourse.lab6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the user story: create a group, add a student, delete a student.
 * Written test-first; see TDD_TABLE.md for the order.
 */
class TestGroup {

    private Group group;
    private Student dana;

    /** Every test starts with an empty group and one student who is not in it yet. */
    @BeforeEach
    void setUp() {
        group = new Group("SE-101");
        dana = new Student(1, "Dana");
    }

    /** A new group keeps its name and starts empty. */
    @Test
    void test_createGroup() {
        assertEquals("SE-101", group.getName());
        assertEquals(0, group.size());
    }

    /** An added student is in the group. */
    @Test
    void test_addStudent() {
        group.addStudent(dana);

        assertTrue(group.contains(dana));
        assertEquals(1, group.size());
    }

    /** A second student with the same id is refused, so nobody is in a group twice. */
    @Test
    void test_addExistingStudent() {
        group.addStudent(dana);

        boolean added = group.addStudent(new Student(1, "Dana"));

        assertFalse(added);
        assertEquals(1, group.size());
    }

    /** A deleted student is no longer in the group. */
    @Test
    void test_deleteStudent() {
        group.addStudent(dana);

        group.deleteStudent(dana);

        assertFalse(group.contains(dana));
        assertEquals(0, group.size());
    }

    /** Deleting someone who is not in the group reports false and changes nothing. */
    @Test
    void test_deleteMissingStudent() {
        group.addStudent(dana);

        boolean deleted = group.deleteStudent(new Student(2, "Omer"));

        assertFalse(deleted);
        assertEquals(1, group.size());
    }

    /** null is not a student: adding it throws and leaves the group empty. */
    @Test
    void test_addNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> group.addStudent(null));
        assertEquals(0, group.size());
    }
}
