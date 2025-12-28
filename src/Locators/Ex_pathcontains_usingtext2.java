package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex_pathcontains_usingtext2 {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
//		driver.findElement(By.xpath("//a[contains(text(),'new')]")).click(); 
		
		driver.findElement(By.linkText("Forgotten password?")).click();
		
		

	}

}
