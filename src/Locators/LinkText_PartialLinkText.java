package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText_PartialLinkText {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML for X path\\link.html");
		driver.manage().window().maximize();
//		driver.findElement(By.linkText("Facebook")).click();
//		driver.findElement(By.partialLinkText("Face")).click();
		
		
		driver.findElement(By.linkText("Forgotten password?")).click();

		
	}

}
