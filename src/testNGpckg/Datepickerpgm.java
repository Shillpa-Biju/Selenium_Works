package testNGpckg;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepickerpgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement d=driver.findElement(By.xpath("//*[@id=\"datepicker1\"]"));
		d.click();
		datepickermethod("August 2026","24");
	}

	private void datepickermethod(String expecmonth, String expecdate) 
	{
		while(true)
		{
			String month=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			
			System.out.println("Month:" +month);
			if(month.equals(expecmonth))
			{
				break;
			}
			else
			{
				 driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
				
			}
		}
		
		List<WebElement> date=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement d:date)
		{
			String dat=d.getText();
			if(dat.equals(expecdate))
			{
				d.click();
				System.out.println("Date selected");
				break;
			}
		}
		
		
		// TODO Auto-generated method stub
		
	}

}
