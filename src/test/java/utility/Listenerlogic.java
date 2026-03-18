package utility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listenerlogic implements ITestListener
{
	public static WebDriver driver;
	
	static String pathofScreenshot(String status)
	{
	
	Date d1= new Date();
	String format1= d1.toString();
	String date= format1.substring(8, 10);
	System.out.println(date);
	
	String month= format1.substring(4, 7);
	System.out.println(month);
	String year = format1.substring(format1.length()-4);
	System.out.println(year);
	String format2= date.concat( month).concat( year);
	String hour=format1.substring(11, 13);
	System.out.println(hour);
	String mins=format1.substring(14, 16);
	System.out.println(mins);
	String sec=format1.substring(17, 19);
	System.out.println(sec);
	String format3=hour.concat(" ").concat(mins).concat(" ").concat(sec);
	
	String path="C:\\Users\\asmit\\eclipse-workspace62\\Amazon_Project\\test-output\\Screenshot\\"+status+"\\"+format3+"";
	return path;
	}
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		TakesScreenshot ts= (TakesScreenshot) driver;
		File Source=ts.getScreenshotAs(OutputType.FILE);
		
		   String path1=        pathofScreenshot("Pass");
		File Destinstion=new File(path1+result.getName()+".png");
		try {
			FileHandler.copy(Source, Destinstion);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
	
		TakesScreenshot ts= (TakesScreenshot) driver;
		File Source=ts.getScreenshotAs(OutputType.FILE);
		   String path1=        pathofScreenshot("fail");
		File Destinstion=new File(path1+result.getName()+".png");
		try {
			FileHandler.copy(Source, Destinstion);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

}
