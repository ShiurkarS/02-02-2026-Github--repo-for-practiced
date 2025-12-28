package Webelements_and_itsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex1_Sendkeys {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		WebElement Username = driver.findElement(By.id("email"));
//		
//		Username.sendKeys("Shubham");
		
		
      driver.findElement(By.name("email")).sendKeys("Shubham");
      
		
		
		
		
	}
	

}
