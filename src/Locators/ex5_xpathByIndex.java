package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex5_xpathByIndex {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
//	driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();

//	driver.findElement(By.xpath("(//input[contains(@type,'text')])[1]")).sendKeys("SHUBHAM");
		
		
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("Hi from shubham");
		
		
	
		
	
	

	
	

	
	
	}

}
