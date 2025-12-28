package Webelements_and_itsmethods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex8_getAttribute1 {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
	
//	String value = driver.findElement(By.xpath("//input[contains(@type,'text')]")).getAttribute("placeholder");
//	
//	System.out.println(value);
	

//	String value2 = driver.findElement(By.xpath("//input[contains(@type,'password')]")).getAttribute("placeholder");
//	
//	System.out.println(value2);
		
		
		
		
	@Nullable
	String SS2 = driver.findElement(By.xpath("//input[@type='password']")).getAttribute("placeholder");
	System.out.println(SS2);
	
	
		
	}

}
