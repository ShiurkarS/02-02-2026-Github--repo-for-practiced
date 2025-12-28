package Practice3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page4 {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(3000);
		
		
		page1 login=new page1(driver);
		login.page1UN();
		login.page1PWD();
		login.page1LOGIN();
		Thread.sleep(3000);
		
		page2 mainpage=new page2(driver);
		mainpage.page2LOGO();
		mainpage.page2MENU();
		Thread.sleep(3000);
		 
	    page3 logout=new page3(driver);
	    logout.page3LOGOUT();
	    Thread.sleep(3000);
	    
	
	}

}
