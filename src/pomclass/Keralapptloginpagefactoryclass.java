package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Keralapptloginpagefactoryclass {
	WebDriver driver;
	
	@FindBy(id="ulogin")WebElement pptusername;
	@FindBy(id="upass")WebElement pptpassword;
	@FindBy(id="sub_logbtn")WebElement pptlogin;
	
	
	
	public Keralapptloginpagefactoryclass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		// TODO Auto-generated constructor stub
	}

	public void pagesetup(String username,String password)
	{
		pptusername.sendKeys(username);
		pptpassword.sendKeys(password);
	}
	
	public void loginpage()
	{
		pptlogin.click();
	}
}
