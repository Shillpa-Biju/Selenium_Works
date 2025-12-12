package testNGpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Draganddropuniversitypgm {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html");	
		driver.manage().window().maximize();
     }
	
	@Test
	public void login()
	{
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement dest=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p"));
		Actions act=new Actions(driver);
		act.dragAndDrop(src, dest);
		act.perform();
	}

}
