# Lab 6: Test Driven Development

A Java feature built with Test Driven Development (TDD), for this user story:

> As a user, I need a program that lets me create groups of students. I also need to be able to add a student to a group and delete a student from it.

Every test was written before the code that makes it pass. Each step of the TDD loop is its own git commit, and [`TDD_TABLE.md`](TDD_TABLE.md) lists them as the iteration table the assignment asks for.

## Contents

| Path | What it is |
|------|------------|
| `StudentGroups/` | Maven project (Java 17+, JUnit 5) |
| `StudentGroups/src/main/java/testingCourse/lab6/Group.java` | A named group. Add, find and delete students, no duplicates |
| `StudentGroups/src/main/java/testingCourse/lab6/Student.java` | A student. Two students with the same id are equal |
| `StudentGroups/src/test/java/testingCourse/lab6/TestGroup.java` | 6 JUnit tests |
| `TDD_TABLE.md` | Iteration table: one row per Red, Green or Refactor step, with the commit hash |
| `*.pdf` | Assignment and reading material |

## Behaviour

| Method | Result |
|--------|--------|
| `new Group(name)` | Empty group with that name |
| `addStudent(s)` | `true` if added, `false` if a student with the same id is already in the group. Throws `IllegalArgumentException` for `null` |
| `contains(s)` | `true` if a student with the same id is in the group |
| `deleteStudent(s)` | `true` if removed, `false` if no student with that id was in the group |
| `size()` | Number of students |

## Run the tests

```
cd StudentGroups
mvn test
```

Maven isn't installed system-wide on this machine. Either install it with `sudo pacman -S maven`, or use the copy that comes with IntelliJ: `/opt/intellij-idea-ultimate-edition/plugins/maven-plugin/lib/maven3/bin/mvn test`. In IntelliJ, open `StudentGroups/pom.xml` as a project and click the green ▶ next to `TestGroup`.

## The TDD process

```
Red  ──►  Green  ──►  Refactor
 ▲                       │
 └───────────────────────┘   next behaviour
```

1. **Red:** write a test for the next behaviour. It fails, or doesn't compile.
2. **Green:** write the least code that makes all tests pass.
3. **Refactor:** clean up the code while the tests stay green.

The behaviours, in order: create a group, add a student, refuse a duplicate student, delete a student, delete a student who isn't in the group, reject `null`.

## Checking the history

The commit hashes in `TDD_TABLE.md` show exactly what changed in each step:

```
git log --oneline --reverse -- lab6            # every step, in order
git show 77402e8                               # the change for one row
```
