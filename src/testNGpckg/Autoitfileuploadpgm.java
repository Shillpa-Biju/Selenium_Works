package testNGpckg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Autoitfileuploadpgm {
ChromeDriver driver;

@BeforeTest
public void beforetest()
{
	driver=new ChromeDriver();
	driver.get("https://www.ilovepdf.com/pdf_to_word");
}
@SuppressWarnings("deprecation")
@Test
public void main() throws Exception
{
	driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
	Thread.sleep(3000);
	
	Runtime.getRuntime().exec("C:\\Users\\Shilpa\\Documents\\AutoItpgm\\pdftoword_fileuploadpgm.exe");
	Thread.sleep(5000);
}
}
