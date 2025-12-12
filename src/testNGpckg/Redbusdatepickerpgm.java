package testNGpckg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Redbusdatepickerpgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement cal=driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[1]/div/span[2]"));
		cal.click();
		datatimemethod("April 2026","20");
	}

	private void datatimemethod(String expecmonth, String expecdate) 
	{
		while(true)
		{
			WebElement month=driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div"));
			String mon=month.getText();
			
			if(mon.equals(expecmonth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/i[2]")).click();
				;
			}
		}
		
		List<WebElement> date=driver.findElements(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div/div/div/div/div/ul/li/div/div/span"));
		for(WebElement d:date)
		{
			String cd=d.getText();
			
			if(cd.equals(expecdate))
			{
				d.click();
				break;
			}
		}
		
		
		// TODO Auto-generated method stub
		
	}

}
