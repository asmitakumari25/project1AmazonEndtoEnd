package Amazonpackage;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Amazonpackage.Amazon_Project.HomePage;
import Amazonpackage.Amazon_Project.LoginPage;
import utility.Baseclass;
import utility.Listenerlogic;
import utility.retrylogic;
@Listeners(Listenerlogic.class)
public class tasecase2_logintoamaoznAndlogout extends Baseclass
{
	
	@Test(retryAnalyzer=retrylogic.class)
	public void withValidCredentialsandLogOut()
	{
		HomePage Hp=new HomePage(driver);
		Hp.HoverOverOnAccountandList(driver);
		Hp.Signinclick();
		
		
		  LoginPage loginpage=new LoginPage(driver);
	        loginpage.EnterUsername();
	        loginpage.button1();
	        loginpage.EnterPassword();
	        loginpage.Button2();
	        
	        
	        Hp.HoverOverOnAccountandList(driver);
	        Hp.logout();
	}
	

}
