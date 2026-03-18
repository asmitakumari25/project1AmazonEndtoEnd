package Amazonpackage.Amazon_Project;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage1 
{
	
	public Productpage1(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
		
		@FindBy(xpath="//input[@aria-label=\"Add to Wish List\"]")
		 private WebElement Wishlistpd;
		
		
		@FindBy(xpath="//input[@aria-label=\"Continue shopping\"]")
		 private WebElement continuebutton;
		
		@FindBy(xpath="(//span[@id='submit.add-to-cart'])[2]")
		 private WebElement AddtoCart;
		
		@FindBy(xpath="//span[@class='a-button a-button-primary attach-button-large attach-primary-cart-button']")
		 private WebElement Cart;
		
		
		public void AddToWishlist() throws InterruptedException
		{
			Wishlistpd.click();
			Thread.sleep(4000);
			continuebutton.click();
			
		}
		
		
		public void Add_to_Cart() throws InterruptedException
		{	Thread.sleep(4000);
			AddtoCart.click();
			Thread.sleep(4000);
			Cart.click();
			
			
			
		}
		
		
			
	
	}

	


