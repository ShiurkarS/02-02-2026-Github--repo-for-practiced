package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex8_Name {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for xpath\\sample3.html");
		driver.manage().window().maximize();
//		driver.findElement(By.name("shubham")).sendKeys("ABCD");
//		driver.findElement(By.name("shiurkar")).sendKeys("XYZA");
		
		driver.findElement(By.name("shubham")).sendKeys("shubham");
				
	}

}
