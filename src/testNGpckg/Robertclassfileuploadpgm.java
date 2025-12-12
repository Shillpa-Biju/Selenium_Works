package testNGpckg;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Robertclassfileuploadpgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fileupload() throws Exception
	{
		WebElement btn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		btn.click();
		fileUpload("C:\\Users\\Shilpa\\Documents");
		/*
		 * fileUpload(
		 * "https://d.docs.live.net/41127b3c5e0552c7/Documents/Shillpa_Biju_Varghese__Resume%20(1).docx"
		 * );
		 */
	}

	private void fileUpload(String p) throws Exception{
		//set or store the filepath in clipboard
		StringSelection strSelection=new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection,null);
		
		Robot rob=new Robot();
		rob.delay(3000);
		rob.keyPress(KeyEvent.VK_CONTROL);
		rob.keyPress(KeyEvent.VK_V);
		rob.keyRelease(KeyEvent.VK_V);
		
		rob.keyRelease(KeyEvent.VK_CONTROL);
		
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		
		// TODO Auto-generated method stub
		
	}
	
	
	

}
