package testNGpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandledemopracticepgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception
	{
		String parentwindow=driver.getWindowHandle();
		System.out.println("Title:" + driver.getTitle());
		
		driver.findElement(By.xpath("//*[@id=\"Tabbed\"]/a/button")).click();
		Thread.sleep(2000);
		driver.switchTo().window(parentwindow);
		
		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"Seperate\"]/button")).click();
		System.out.println("Title:"+ driver.getTitle());
		Thread.sleep(2000);
		driver.switchTo().window(parentwindow);
		
		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"Multiple\"]/button")).click();
		System.out.println("Title:" +driver.getTitle());
		Thread.sleep(2000);
	
				
		
	}

}
