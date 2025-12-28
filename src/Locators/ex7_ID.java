package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex7_ID {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for xpath\\sample2.html");
		driver.manage().window().maximize();
//	    driver.findElement(By.id("SHUBH123")).sendKeys("ABCD");
//	    driver.findElement(By.id("SHUBH1234")).sendKeys("XYZA");
		
		
		
		
		driver.findElement(By.id("SHUBH123")).sendKeys("SHUBHAM");
		
		
		
		
		
		
	}

}
