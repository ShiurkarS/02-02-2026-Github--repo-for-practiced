package Actionclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
//		WebElement electronics = driver.findElement(By.xpath("//img[@alt='Electronics']"));
//		
//		Actions Act=new Actions(driver);
//		
//		Act.moveToElement(electronics).perform();
//	
//		Act.moveToElement(electronics).contextClick().perform()
//		;	
//		Act.contextClick(electronics).perform();
		
		
		
		
		
		

		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
	
		
		
		
		
		
		
	
		
		
	
		
		

		
		
		
     
		
		
		
		
		
		 
		
		
		
	}

}
