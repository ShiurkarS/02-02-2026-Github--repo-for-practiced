package CSS_Selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//		driver.findElement(By.cssSelector("name='email'"));
//		driver.findElement(By.cssSelector("id#email"));
//		driver.findElement(By.xpath("[name^=email]"));
		
//		driver.findElement(By.xpath("[type^=sub]")).click();
		
//		driver.findElement(By.xpath("[type*='bmi']")).click();
		
		
		driver.findElement(By.cssSelector("[type$=ext]")).sendKeys("ddeedd");
		
		
		
		
		
		
		
		
	
	
	}

}
