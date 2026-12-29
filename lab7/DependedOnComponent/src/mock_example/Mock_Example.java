package mock_example;

public class Mock_Example {
	public static class LogAnalyzer
	{
		private IWebService service;

		public LogAnalyzer(IWebService service) {
			this.service = service;
		}

		public void Analyze(String fileName) throws Exception {
			if (fileName.length() < 8) {
				service.LogError("File name too short: "+fileName);
			}			
		}		
	}
	public static class WebService implements IWebService {
		public void LogError(String message) {
			System.out.print(message);
		}
	}
}
