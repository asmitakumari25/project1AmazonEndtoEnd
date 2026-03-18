package Amazonpackage.Amazon_Project;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultpage 
{
	
	public SearchResultpage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
		@FindBy(xpath="//a[@class='a-link-normal s-line-clamp-2 puis-line-clamp-3-for-col-4-and-8 s-link-style a-text-normal']")
		 private List<WebElement> allproducts;
		
		
		public void clickFirstProduct_movingTheControl(WebDriver driver)
		{
			allproducts.get(0).click();
			Set<String>ids=driver.getWindowHandles();
			Iterator<String> id=ids.iterator();
			String parentid=id.next();
			String childid=id.next();
			driver.switchTo().window(childid);
			
			
		}
		
		
		
			
	
	}

	


