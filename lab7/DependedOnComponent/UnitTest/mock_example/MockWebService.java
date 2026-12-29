package mock_example;

public class MockWebService implements IWebService {
    public String lastError;

    public void LogError(String message) {
        lastError = message;
    }
}
