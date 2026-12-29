package constructorInjection_example;

import common.FileChecker;
import constructorInjection_example.ConstructorInjection.LogAnalyzer;

public class MainConstructorInjection {

	public static void main(String[] args) throws Exception {
		ConstructorInjection cIE = new ConstructorInjection();

		LogAnalyzer logA = cIE.new LogAnalyzer(new FileChecker());

		String fileName = "test.docx";
		System.out.print(logA.IsValidLogFileName(fileName));
	}
}
