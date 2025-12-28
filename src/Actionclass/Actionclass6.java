package Actionclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass6 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		
//		driver.manage().window().maximize();
//		
//		Thread.sleep(3000);
//		
//		Actions Act=new Actions(driver);
//		
//		Act.scrollByAmount(0, 300).perform();
		
		
		
//		Actions Act=new Actions(driver);
//		
//		Act.scrollByAmount(0, 300).perform();
//		
//		Thread.sleep(3000);
//		
//		Act.scrollByAmount(0, -300).perform();
		
		Thread.sleep(3000);
		
		
		Actions act=new Actions(driver);
		
		act.scrollByAmount(0, 300).perform();
		
		
		Thread.sleep(300);
		
		act.scrollByAmount(0, -300).perform();
		
		
		
		
				
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	   
		
		
		
		
	}

}
