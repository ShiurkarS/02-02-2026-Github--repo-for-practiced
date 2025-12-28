package Perform_ScrollUp_Scrolldown;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1 {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/login/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
//		JavascriptExecutor jse=(JavascriptExecutor)driver;
//		jse.executeAsyncScript("window.scrollBy(0,300)");
//		
//		
//		Thread.sleep(3000);
//		
//		jse.executeAsyncScript("window.scrollBy(0,-50)");
		
		
		
		
	  JavascriptExecutor jse = (JavascriptExecutor)driver;
	  jse.executeAsyncScript("window.scrollBy(0,300)");
	  
	  
		
		
		
	
		
		
		
		
		
		
	}

}
