package Perform_ScrollUp_Scrolldown;

import java.awt.Desktop.Action;
import java.awt.Window;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sample3{
	
	public static void main(String[] args) throws InterruptedException {
		
		
       WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/login/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		
		
		
		
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		
//		jse.executeScript("window.scrollBy(0,300)");
//		
//		Thread.sleep(3000);
//		
//		jse.executeScript("window.scrollBy(0,-300)");
//		
//		Thread.sleep(3000);
		
		
//		javascriptexecutor using element
		
		
//		WebElement contact = driver.findElement(By.xpath("//a[text()='Contact uploading and non-users']"));
		
		
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		jse.executeScript("arguments[0].scrollIntoView();",contact);
		
		
		
		
		
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		
//		jse.executeScript("orgument[0].scrollIntoView", jse);
		
		
		
		
				
		
		
		
//		JavascriptExecutor jse = (JavascriptExecutor)driver;
//		
//		jse.executeScript("window.scrollBy(0,300)");
		
		
		Actions act=new Actions(driver);
		
		act.scrollByAmount(0, 3000);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}