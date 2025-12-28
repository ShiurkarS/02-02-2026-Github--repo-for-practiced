package Webelements_and_itsmethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex8_getAttribute2 {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("abc"); 
		   
		 
//		  String text = driver.findElement(By.xpath("//input[@id='email']")).getAttribute("value"); 
//		  System.out.println(text); 
		
		
		
//		@Nullable
////		String text = driver.findElement(By.xpath("//input[@type='text']")).getAttribute("value");
////		System.out.println(text);
		
		

		@Nullable
		String SS = driver.findElement(By.xpath("//input[@id='email']")).getAttribute("value");
		
		System.out.println(SS);
		
		String SS2 = driver.findElement(By.xpath("//input[@type='password']")).getAttribute("placeholder");
		System.out.println(SS2);
		
		
		
		
		
		
	}


	
	
	
}
