package testNGpckg;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriventestpgm2 {
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");	
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception 
	{
		FileInputStream f=new FileInputStream("C:\\Users\\Shilpa\\Desktop\\Selenium_Works\\Datadriventest.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(f);//open entire workbook
		XSSFSheet sh=wb.getSheet("Login");//particular sheet to open
		int rowcount=sh.getLastRowNum(); //row count
		
		for(int i=1;i<=rowcount;i++)
		{
			String Username=sh.getRow(i).getCell(0).getStringCellValue();
			String Password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("Username:" +Username);
			System.out.println("Password:" +Password);
			driver.navigate().refresh();
		
		
		WebElement uname=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		uname.sendKeys(Username);
		
		WebElement passw=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		passw.sendKeys(Password);
		Thread.sleep(2000);
		
		WebElement subbutton=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		subbutton.click();
		
		String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl();
		
		XSSFCell cell=sh.getRow(i).createCell(2);
		if(expectedurl.equals(actualurl))
		{
			System.out.println("Login Success");
			cell.setCellValue("pass");
		}
		
		else
		{
			System.out.println("Login fail");
			cell.setCellValue("fail");
		}
		
		FileOutputStream opstream=new FileOutputStream("C:\\Users\\Shilpa\\Desktop\\Selenium_Works\\Datadriventesting (3).xlsx");
		wb.write(opstream);
		
		/*
		 * if(expectedurl.equals(actualurl)) { System.out.println("Login success"); }
		 * else { System.out.println("Login fail"); }
		 */		
		}
		
	}
}
