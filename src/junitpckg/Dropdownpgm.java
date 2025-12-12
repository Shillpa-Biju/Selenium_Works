package junitpckg;

import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpgm {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		
		WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		Select obj1=new Select(day);
		obj1.selectByValue("05");
		
		WebElement month=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		Select obj=new Select(month);
		obj.selectByVisibleText("APR");
		
		WebElement year=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
		Select obj2=new Select(year);
		obj2.selectByIndex(3);
		
		
	}
	

}
