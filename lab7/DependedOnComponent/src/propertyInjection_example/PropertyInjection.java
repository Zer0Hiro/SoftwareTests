package propertyInjection_example;

import common.FileChecker;
import common.IFileChecker;

public class PropertyInjection {
	public static class LogAnalyzer
	{
		private IFileChecker checker = new FileChecker();

		public void setFileChecker(IFileChecker checker) {
			this.checker = checker;
		}

		public boolean IsValidLogFileName(String fileName, String extName) throws Exception {
			if (!checker.exists(fileName)) {
				throw new Exception("No log file with that name exists");
			}
			if( !fileName.toLowerCase().endsWith("." + extName)) {
				return false;
			}
			return true;			
		}		
	}	
}
