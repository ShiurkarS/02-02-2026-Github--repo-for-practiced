package Handling_customize_listbox;

import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex1{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		 
//		WebElement month = driver.findElement(By.xpath("//select [@name='birthday_month']"));
//		
//		Thread.sleep(3000);
		
		
//		Actions act=new Actions(driver);
//		act.click(month).perform();
//		
//		act.sendKeys(Keys.ARROW_DOWN);
//		act.sendKeys(Keys.ARROW_DOWN);
//		act.sendKeys(Keys.ARROW_DOWN);
//		act.sendKeys(Keys.ARROW_DOWN);
//		
//		Thread.sleep(1000);
//		
//		
//		act.sendKeys(Keys.ENTER).perform();
		
		
		
		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		
		Actions act=new Actions(driver);
		
		act.moveToElement(month).click().perform();
		
		Thread.sleep(3000);
		
	    for(int i=0; i<=5; i++) {
	    	
	    	act.sendKeys(Keys.ARROW_DOWN).perform();
	    	
	    	
	    }
		
		
				
		
		
		
		
		
		
		
		
		
		
		

		
		
		
		
		
		
		
		
		
		
		
	
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}