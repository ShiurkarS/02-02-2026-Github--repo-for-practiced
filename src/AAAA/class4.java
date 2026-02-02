package AAAA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class4 {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		class1 loginpage=new class1(driver);
		loginpage.username();
		loginpage.password();
		loginpage.loginpage();
		Thread.sleep(2000);
		
		
		
		class2 mainpage=new class2(driver);
		mainpage.LOGO();
		mainpage.MENU();
		Thread.sleep(2000);
		
		class3 logout=new class3(driver);
		logout.logout();
		Thread.sleep(2000);
		
		
		
		
	}
	

}
