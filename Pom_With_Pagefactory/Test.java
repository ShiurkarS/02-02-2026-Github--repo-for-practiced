package Pom_With_Pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		
		Mainpage x=new Mainpage(driver);
		
		x.USERNAME();
		x.PASSWORD();
		x.LOGINBUTTON();
		
		Thread.sleep(5000);
		
		
		MenuPage xx=new MenuPage(driver);
		xx.TEXT();
		xx.MENUBUTTON();
		Thread.sleep(5000);
		
		Logout XXX=new Logout(driver);
		XXX.LOGOUTBUTTON();
		
	}

}
