package testNGpckg;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parametrizationfbpgm {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	
	@Parameters({"Username","Password"})
	@Test
	public void login(String Username,String Password)
	{
		System.out.println(Username);
		System.out.println(Password);
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys(Username);
		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
		password.sendKeys(Password);
		WebElement log=driver.findElement(By.xpath("//button[@name='login']"));
		log.click();
		
	}

	
	

}
