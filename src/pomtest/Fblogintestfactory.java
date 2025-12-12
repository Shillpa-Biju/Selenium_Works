package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Fbloginpagefactory;

public class Fblogintestfactory {
	WebDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void pagefactlogin()
	{
		Fbloginpagefactory obj=new Fbloginpagefactory(driver);
		obj.setvalues("sdf@gmail.com","sdf1234");
		obj.login();
	}

}
