package Tests;

import org.testng.annotations.Test;

import Base.BaseTests;
import Pages.LoginPage;

public class LoginTest extends BaseTests {


	@Test
	public void testValidLogin() {

	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.enterUsername("admin@yourstore.com");
	    loginPage.enterPassword("admin");
	    loginPage.clickLogin();

	    System.out.println("Title of the page is : " + driver.getTitle());
	    
	}
}