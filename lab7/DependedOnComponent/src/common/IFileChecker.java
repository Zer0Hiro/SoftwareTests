package common;

// What any file checker should be able to do
public interface IFileChecker {
    boolean exists(String fileName);
}
