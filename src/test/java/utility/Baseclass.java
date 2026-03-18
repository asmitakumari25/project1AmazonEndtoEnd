package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class Baseclass extends Listenerlogic
{	
	@BeforeMethod
	@Parameters("browser")
	public void launchbrowser(String whichBrowser) throws InterruptedException
	
	{if(whichBrowser.equals("chrome"))
	{	
		driver=new ChromeDriver();
		
	}

	if(whichBrowser.equals("edge"))
	{
		driver=new EdgeDriver();
		
	}

	if(whichBrowser.equals("firefox"))
	{
		driver=new FirefoxDriver();
	
	}
		
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
	}
	
	
	
	/*@AfterMethod
	public void closeBrowser()
	{
		driver.quit();
	}*/
	
		
	

}
