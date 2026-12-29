package propertyInjection_example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import common.StubFileChecker;
import propertyInjection_example.PropertyInjection.LogAnalyzer;

class PropertyInjectionTest {

    LogAnalyzer logA = new LogAnalyzer();

    @Test
    void sameExtensionIsValid() throws Exception {
        logA.setFileChecker(new StubFileChecker(true));
        assertTrue(logA.IsValidLogFileName("report.docx", "docx"));
    }

    @Test
    void otherExtensionIsNotValid() throws Exception {
        logA.setFileChecker(new StubFileChecker(true));
        assertFalse(logA.IsValidLogFileName("report.pdf", "docx"));
    }

    @Test
    void missingFileThrows() {
        logA.setFileChecker(new StubFileChecker(false));
        assertThrows(Exception.class, () -> logA.IsValidLogFileName("report.docx", "docx"));
    }
}
