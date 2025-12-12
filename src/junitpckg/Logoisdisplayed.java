package junitpckg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdisplayed {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void logomethod()
	{
	  WebElement logo=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
	  boolean b=logo.isDisplayed();
	  System.out.println("Logo is displayed:"+b);
	}
	
	@Test
	public void radiomethod()
	{
	  WebElement radiobutton =driver.findElement(By.xpath("//input[@value='f']"));
	  radiobutton.click();
	  boolean a= radiobutton.isSelected();
	  System.out.println("Radio button is selected:" +a);
	}
	
	@Test
	public void checkboxmethod()
	{
		WebElement checkbox=driver.findElement(By.xpath("//input[@class='nomargin']"));
		checkbox.click();
		boolean c=checkbox.isSelected();
		System.out.println("Checkbox is selected:" +c);
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}

	

}
