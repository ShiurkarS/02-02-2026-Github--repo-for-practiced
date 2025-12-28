
package Perform_ScrollUp_Scrolldown;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample2 {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		
		jse.executeAsyncScript("document.body.scrollBy(0,300)");
		
		
		
		Thread.sleep(2000);
		
		
		
	}

}
