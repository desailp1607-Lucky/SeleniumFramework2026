package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTests {
	
	protected WebDriver driver;
	
	
	@BeforeMethod
	public void SetUp() {
		
		driver = new ChromeDriver();
		driver.get("https://admin-demo.nopcommerce.com/login");
		
	}
	
	@AfterMethod
public void teardown() {
	
	if(driver !=null) {
		driver.quit();
	}
	
}
}

	
	



