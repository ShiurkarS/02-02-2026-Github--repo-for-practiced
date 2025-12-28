package Pom_With_Pagefactory_DDF2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class runningpage {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		
		
		loginpage login=new loginpage(driver);
		login.inploginpageusername();
		login.inploginpagepassword();
		login.clickloginpageclick();
		
		Thread.sleep(5000);
		
		mainpage mainpage=new mainpage(driver);
		mainpage.logomainpagelogo();
		mainpage.menumainpageclick();
		Thread.sleep(5000);
		
		logoutpage logout=new logoutpage(driver);
		logout.logoutlogoutpage();
		
		
		
	}

}
