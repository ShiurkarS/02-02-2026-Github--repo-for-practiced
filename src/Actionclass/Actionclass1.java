package Actionclass;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass1 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().window().maximize();
		
		
//	WebElement loginbutton = driver.findElement(By.xpath("//div[@class='H6-NpN _3N4_BX']"));
//	
//	Thread.sleep(3000);
//	
//  Actions act=new Actions(driver);
//	  
//	  act.moveToElement(loginbutton).perform();
//	  
//	  Thread.sleep(3000);
//  
//
//	  
//  driver.findElement(By.xpath("(//li[@class='AT0fUR'])[6]")).click();
		
		
		WebElement mob = driver.findElement(By.xpath("(//img[@class='_2puWtW _3a3qyb'])[2]"));
		
		Actions act=new Actions(driver);
		
		act.moveToElement(mob).click().perform();
		
				
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	    
		
		
		
		
		}
	 	

}
