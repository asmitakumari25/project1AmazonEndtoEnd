package Amazonpackage.Amazon_Project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{	WebDriver driver;

	@FindBy(name="email")
	private WebElement Username;
	
	@FindBy(id="continue")
	private WebElement continueb1;

	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id="signInSubmit")
	private WebElement Signinb2;
	
	
	
	public void EnterUsername()
	{
		Username.sendKeys("asmitabittu@gmail.com");
	}
	
	public void button1()
	{
		continueb1.click();
	}
	
	public void EnterPassword()
	{
		password.sendKeys("Asmit@2501");;
	}
	
	public void Button2()
	{
		Signinb2.click();
	}
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	

}
