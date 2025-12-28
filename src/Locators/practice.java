package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		
//		driver.findElement(By.xpath("//input[@type='text']"));// Attribute
//		driver.findElement(By.xpath("//a[text()='Forgotten password?']"))  //Text
//		driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"))//containstext
//		driver.findElement(By.xpath("//button[contains(@name,'login')]")); //containsattribute
//		driver.findElement(By.linkText("Forgotten password?"));// linktext
//		driver.findElement(By.partialLinkText("Forgotten"))//partiallink text
		
		
		
	}

}
