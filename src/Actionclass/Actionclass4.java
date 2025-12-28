package Actionclass;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
//	WebElement doubleclick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
//	
//	Actions act=new Actions(driver);
//	
//	act.moveToElement(doubleclick).doubleClick().perform();
//	
//	Thread.sleep(3000);
//	
//	act.doubleClick().perform();
		
		
//		WebElement doubleclick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
//		
//		Actions Act=new Actions(driver);
//		
//		Act.moveToElement(doubleclick).doubleClick().perform();
//		
//		Thread.sleep(3000);
//		
//		
//		//extra Practiced
//		
//		Alert alt = driver.switchTo().alert();
//		
//		alt.accept();
		
		
		
		WebElement doubleclick = driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
		
		Actions act=new Actions(driver);
		
		act.moveToElement(doubleclick).doubleClick().perform();
		
		
		
	    
	    
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	
	
	    
	    
	    	}

}
