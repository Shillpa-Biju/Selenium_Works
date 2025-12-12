package testNGpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Paramspgm3practice {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"Username","Password"})
	@Test
	public void login(String Username,String Password)
	{
		WebElement user=driver.findElement(By.xpath("//input[@id='ulogin']"));
		user.sendKeys(Username);
		
		WebElement password=driver.findElement(By.xpath("//input[@id='upass']"));
		password.sendKeys(Password);
		
		WebElement log=driver.findElement(By.xpath("//input[@id='sub_logbtn']"));
		log.click();
	}
	

}
