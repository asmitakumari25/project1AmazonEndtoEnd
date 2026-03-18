package Amazonpackage;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Amazonpackage.Amazon_Project.HomePage;
import Amazonpackage.Amazon_Project.LoginPage;
import Amazonpackage.Amazon_Project.Productpage1;
import Amazonpackage.Amazon_Project.SearchResultpage;
import utility.Baseclass;
import utility.Listenerlogic;
import utility.retrylogic;
@Listeners(Listenerlogic.class)
public class tasecase3_login_searching_wishlist_cartAndLogout extends Baseclass

{
	@Test(retryAnalyzer=retrylogic.class)
	
	public void serachingTheProduct_Wl_Cart() throws InterruptedException
	{
		HomePage Hp=new HomePage(driver);
		Hp.HoverOverOnAccountandList(driver);
		Hp.Signinclick();
		
		
		 LoginPage loginpage=new LoginPage(driver);
	        loginpage.EnterUsername();
	        loginpage.button1();
	        loginpage.EnterPassword();
	        loginpage.Button2();
	        
	      Hp.SearchingProduct();
	      
	      
	      SearchResultpage sp=new SearchResultpage(driver);
	      sp.clickFirstProduct_movingTheControl(driver);
	      
	      Productpage1 p1=new Productpage1(driver);
	      p1.AddToWishlist();
	      Thread.sleep(2000);
	      p1.Add_to_Cart();
	      
	      Hp.HoverOverOnAccountandList(driver);
	      Hp.logout();
	      
	      
	}

}
