package propertyInjection_example;

import propertyInjection_example.PropertyInjection.LogAnalyzer;

public class MainPropertyInjection {

	public static void main(String[] args) {
		LogAnalyzer logA = new LogAnalyzer();
		String fileName = "test.docx";
		String extension = "docx";
		
		try {
			System.out.print(logA.IsValidLogFileName(fileName, extension));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
