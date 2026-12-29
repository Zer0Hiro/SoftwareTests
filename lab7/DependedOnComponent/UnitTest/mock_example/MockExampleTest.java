package mock_example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import mock_example.Mock_Example.LogAnalyzer;

class MockExampleTest {

    MockWebService mock = new MockWebService();
    LogAnalyzer logA = new LogAnalyzer(mock);

    @Test
    void shortNameIsReported() throws Exception {
        logA.Analyze("a.docx");
        assertEquals("File name too short: a.docx", mock.lastError);
    }

    @Test
    void longNameIsNotReported() throws Exception {
        logA.Analyze("report.docx");
        assertNull(mock.lastError);
    }
}
