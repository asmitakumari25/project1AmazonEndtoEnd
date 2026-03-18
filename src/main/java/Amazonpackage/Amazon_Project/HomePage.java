package Amazonpackage.Amazon_Project;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage
{	
	WebDriver driver;

	@FindBy(xpath="//span[@class='nav-line-2 ']")
	private WebElement accountAndList;
	
	@FindBy(xpath="//span[@class='nav-action-inner']")
	private WebElement Signin;
	
	public void HoverOverOnAccountandList(WebDriver driver)
	{
		Actions a1= new Actions(driver);
		a1.moveToElement(accountAndList).perform();
	}
	public void Signinclick()
	{
		Signin.click();
		
	}
	
	@FindBy(id="nav-item-signout")
	private WebElement signout;
	
	public void logout()
	{
		signout.click();
	}
	

	@FindBy(id="twotabsearchtextbox")
	public WebElement Search;
	
	public void SearchingProduct()
	{
		Search.sendKeys("Laptop"+Keys.ENTER);
	}
	
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	
	
	
	
	
	

}
