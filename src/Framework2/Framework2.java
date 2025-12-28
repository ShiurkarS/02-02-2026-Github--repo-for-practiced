package Framework2;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import graphql.org.antlr.v4.runtime.tree.xpath.XPath;

public class Framework2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(4000);
		
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("standard_user");
		
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		
	
		String actualtext = driver.getTitle();
		String expectedtext="Swag Labs";
		if(actualtext.equals(expectedtext))
		{
			
			System.out.println("String get match");
		}
		else
		{
			System.out.println("String is not match");
		}
		
	
		
	
		
		
	
	}
	
	

}
