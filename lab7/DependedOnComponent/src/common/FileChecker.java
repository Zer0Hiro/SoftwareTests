package common;

import java.io.File;

// Real FileChecker that checks if a file exists
public class FileChecker implements IFileChecker {
    public boolean exists(String fileName) {
        return new File(fileName).exists();
    }
}
