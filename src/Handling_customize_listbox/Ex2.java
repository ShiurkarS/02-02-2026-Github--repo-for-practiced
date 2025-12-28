package Handling_customize_listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex2{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();;
		driver.get("https://www.facebook.com/r.php");
		driver.manage().window().maximize();
		
//		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
//		
//		Actions act=new Actions(driver);
//		
//		act.click(month).perform();
//	
//       Thread.sleep(2000);
//       
//       act.sendKeys(Keys.END).perform();
//       
//       
//       
//       for(int i=0; i<=6; i++) {
//    	   
//    	   act.sendKeys(Keys.ARROW_UP).perform();
//    	   
//    	   
//       }
		
		
		
		
		
//		  WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
//		  
//		  Actions Act=new Actions(driver);
//		  
//		  Act.moveToElement(month).click().perform();
//		  
//		  Act.sendKeys(Keys.END).perform();
//		  
//		  Thread.sleep(3000);
//		  
//		  
//		  for(int i=0; i<=5; i++) {
//			  
//			  Act.sendKeys(Keys.ARROW_UP).perform();
//			  
//			  
//			  
//		  }
		  
		
		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		
		Actions Act=new Actions(driver);
		Act.click(month).perform();
		Thread.sleep(3000);
		
		Act.sendKeys(Keys.END);
		
		for(int i=0; i<=5; i++) {
			
			Act.sendKeys(Keys.ARROW_UP).perform();
			
			
		}
		
		
		
		
		
		  
		  
		  
		  
		
		
		
		
		
		
		
		
		
		
       
       
		
		
		
	}
}
