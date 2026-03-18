package utility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;


	public class retrylogic implements IRetryAnalyzer
	{  
		int initialCount=0;
		int retryLogic=2;

		@Override
		public boolean retry(ITestResult result) 
		{ 
			if(initialCount<retryLogic)
			{
				initialCount++;
				return true;
				
			}
			
			return false;
		}

	}



