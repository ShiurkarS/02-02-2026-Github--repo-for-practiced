package Handling_of_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class printing_size {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
//		List<WebElement> allelements = driver.findElements(By.xpath("//a"));
//		
//		int value = allelements.size();
//		
//		System.out.println(value);
		
		
	List<WebElement> allinks = driver.findElements(By.xpath("//a"));
	
	int value = allinks.size();
	
	System.out.println(value);
	
	
		
		
	
		
		
		
		
	}

}
