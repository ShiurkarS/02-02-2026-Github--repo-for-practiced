package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex9_ClassName {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for xpath\\sample4.html");
		driver.manage().window().maximize();
		
//		driver.findElement(By.className("abc")).sendKeys("SHUBHAM");
//		driver.findElement(By.className("xyz")).sendKeys("SHIURKAR");
	}

}
