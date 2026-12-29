package constructorInjection_example;

import common.IFileChecker;

public class ConstructorInjection {
	public class LogAnalyzer
	{
		private IFileChecker checker;

		public LogAnalyzer(IFileChecker checker) {
			this.checker = checker;
		}

		public boolean IsValidLogFileName(String fileName) throws Exception {
			if (!checker.exists(fileName)) {
				throw new Exception("No log file with that name exists");
			}
			if (!fileName.toLowerCase().endsWith(".docx")) {
				return false;
			}
			return true;
		}
	}
}
