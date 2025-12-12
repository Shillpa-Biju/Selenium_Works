package demopckg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/"); //to get the thing that needed
		String exptitle="Google";
		String actualtitle=driver.getTitle();
		if(exptitle.equals(actualtitle))
		{
			System.out.println("Successful");
		}
		else
		{
			System.out.println("Unsuccessful");
		}
		
		
		
		// TODO Auto-generated method stub

	}

}
