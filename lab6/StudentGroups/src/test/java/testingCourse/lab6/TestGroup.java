package testingCourse.lab6;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TestGroup {

    @Test
    void test_createGroup() {
        Group group = new Group("SE-101");

        assertEquals("SE-101", group.getName());
        assertEquals(0, group.size());
    }
}
