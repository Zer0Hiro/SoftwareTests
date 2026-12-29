package constructorInjection_example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import common.StubFileChecker;
import constructorInjection_example.ConstructorInjection.LogAnalyzer;

class ConstructorInjectionTest {

    ConstructorInjection outer = new ConstructorInjection();

    @Test
    void docxIsValid() throws Exception {
        LogAnalyzer logA = outer.new LogAnalyzer(new StubFileChecker(true));
        assertTrue(logA.IsValidLogFileName("report.docx"));
    }

    @Test
    void otherExtensionIsNotValid() throws Exception {
        LogAnalyzer logA = outer.new LogAnalyzer(new StubFileChecker(true));
        assertFalse(logA.IsValidLogFileName("report.pdf"));
    }

    @Test
    void missingFileThrows() {
        LogAnalyzer logA = outer.new LogAnalyzer(new StubFileChecker(false));
        assertThrows(Exception.class, () -> logA.IsValidLogFileName("report.docx"));
    }
}
