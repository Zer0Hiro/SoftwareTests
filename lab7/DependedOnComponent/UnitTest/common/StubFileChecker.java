package common;

public class StubFileChecker implements IFileChecker {
    private boolean answer;

    public StubFileChecker(boolean answer) {
        this.answer = answer;
    }

    public boolean exists(String fileName) {
        return answer;
    }
}
