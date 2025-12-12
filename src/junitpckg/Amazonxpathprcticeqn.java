package junitpckg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonxpathprcticeqn {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?tag=msndeskabkin-21&ref=pd_sl_8m0512m97v_e&adgrpid=1317216540160148&hvadid=82326299627209&hvnetw=o&hvqmt=e&hvbmt=be&hvdev=c&hvlocint=&hvlocphy=149489&hvtargid=kwd-82326918609608:loc-90&hydadcr=5623_2377284&mcid=f13fcffd1964377ea436bb8da9e6f147");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void operation()
	{
		WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		search.sendKeys("mobiles");
		
		
		WebElement smobile=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		smobile.click();
		
		
		/*
		 * WebElement mclck=driver.findElement(By.xpath(
		 * "//a[@href='/mobile-phones/b/?ie=UTF8&node=1389401031&ref_=nav_cs_mobiles']")
		 * ); mclck.click();
		 * 
		 * WebElement itemadd=driver.findElement(By.xpath(
		 * "//img[@src='https://m.media-amazon.com/images/G/31/img23/Wireless/Isha/Xiaomi/octMSO/Redmi_A4_5G_14.png']"
		 * )); itemadd.click();
		 * 
		 * WebElement
		 * addprod=driver.findElement(By.xpath("//input[@name='submit.add-to-cart']"));
		 * addprod.click();
		 */
		
	}

}
