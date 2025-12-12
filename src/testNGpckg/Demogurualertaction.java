package testNGpckg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demogurualertaction {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	@Test
	public void login() throws Exception
	{
		WebElement rcm =driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions rightclick=new Actions(driver);
		 rightclick.contextClick(rcm);
		 rightclick.perform();
		 Thread.sleep(2000);
		 
		 WebElement ed=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span"));
		 ed.click();
		 Thread.sleep(2000);
		 Alert a=driver.switchTo().alert();
		 a.accept();
		 
		 WebElement dc=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		 rightclick.doubleClick(dc);
		 rightclick.perform();
		 Thread.sleep(2000);
		 
		 Alert b=driver.switchTo().alert();
		 String clicktext=b.getText();
		 System.out.println(clicktext);
		 b.accept();
		 
	}

}
