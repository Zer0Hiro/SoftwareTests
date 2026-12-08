# Lab 6: TDD iterations

**User story:** As a user, I need a program that lets me create groups of students. I also need to be able to add a student to a group and delete a student from it.

Project: `StudentGroups/` (Maven, JUnit 5). Run the tests with `mvn test` inside `StudentGroups/`.
Each row below is one git commit on branch `lab6-tdd`. Line numbers are the ones in the file right after that commit.

| # | Stage | Description of iteration | Changed class | Changed method / lines in method | Commit |
|---|-------|--------------------------|---------------|----------------------------------|--------|
| 1 | Red | Add test for creating a group (does not compile: no `Group`) | TestGroup.java | `test_createGroup()`, lines 9-15 | 1eda4bb |
| 2 | Green | Add code for a group with a name and a size | Group.java | New class: constructor, `getName()`, `size()`, lines 1-18 | 02ec58e |
| 3 | Red | Add test for adding a student to a group (does not compile: no `Student`, `addStudent`, `contains`) | TestGroup.java | `test_addStudent()`, lines 18-27; import on line 4 | 5c2b487 |
| 4 | Green | Add code for storing students in a group | Student.java, Group.java | Student: new class, lines 1-20. Group: imports on lines 3-4, field `students` on line 9, line 20 in `size()`, lines 23-29 `addStudent()` and `contains()` | c5ad07b |
| 5 | Red | Add test for adding an existing student (does not compile: `addStudent()` returns void) | TestGroup.java | `test_addExistingStudent()`, lines 30-39; import on line 4 | 7ef5d0f |
| 6 | Red | Add code for checking the student's presence in the group. Test still fails: two `Student` objects with the same id are not equal | Group.java | Lines 23-26 and 28 in `addStudent()` | 49928d5 |
| 7 | Green | Add code for comparing students by id | Student.java | `equals()` and `hashCode()`, lines 21-35 | 77402e8 |
| 8 | Refactor | Reuse `contains()` instead of repeating `students.contains()` | Group.java | Line 24 in `addStudent()` | 2e3d6d2 |
| 9 | Red | Add test for deleting a student from a group (does not compile: no `deleteStudent`) | TestGroup.java | `test_deleteStudent()`, lines 41-51 | 1d04b69 |
| 10 | Green | Add code for deleting a student | Group.java | `deleteStudent()`, lines 35-37 | 973d52c |
| 11 | Red | Add test for deleting a student who is not in the group (does not compile: `deleteStudent()` returns void) | TestGroup.java | `test_deleteMissingStudent()`, lines 53-62 | 9e98fb1 |
| 12 | Green | Add code for reporting whether the student was deleted | Group.java | Lines 35-36 in `deleteStudent()` | 55b1ff0 |
| 13 | Red | Add test for rejecting a null student (fails: nothing is thrown) | TestGroup.java | `test_addNullStudent()`, lines 65-71; import on line 5 | e55ee2c |
| 14 | Green | Add code for rejecting a null student | Group.java | Lines 24-26 in `addStudent()` | ca6ee24 |
| 15 | Refactor | Move the shared group and student into a `@BeforeEach` fixture | TestGroup.java | New `setUp()`, lines 13-20; every test method shortened | 5c99428 |
| 16 | Refactor | Simplify `equals()` with a pattern-matching `instanceof` | Student.java | Line 23 in `equals()` (7 lines became 1) | 934d620 |

**Result:** 6 tests, all passing.
