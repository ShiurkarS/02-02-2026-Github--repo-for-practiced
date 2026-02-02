package Practice111111;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class classmain {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		class1 MAINPAGE=new class1(driver);
		MAINPAGE.Username();
		MAINPAGE.Password();
		MAINPAGE.Login();
	    Thread.sleep(3000);
	    
	    
	    class2 LOGIN=new class2(driver);
	    LOGIN.LOGO();
	    LOGIN.MENU();
	    Thread.sleep(3000);
	    
	    
	    class3 LOGOUT=new class3(driver);
	    LOGOUT.LOGOUT();
	    Thread.sleep(3000);
	    
	}

}
