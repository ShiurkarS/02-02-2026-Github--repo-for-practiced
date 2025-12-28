package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex7_tagname {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for xpath\\sample1.html");
		driver.manage().window().maximize();
//		driver.findElement(By.tagName("input")).sendKeys("SHUBHAM");
//		driver.findElement(By.tagName("input")).sendKeys("SHIURKAR");
		
		driver.findElement(By.tagName("input")).sendKeys("debhebehed");
		
		
	}
	

}
