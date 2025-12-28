package Handling_of_multiple_elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class print_data_using_size {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML practiced\\Checkboxes.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
//		List<WebElement> allcheckboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
//		
//		
//		for(int i=0; i<=4; i++)
//		{
//			
//			allcheckboxes.get(i).click();
//			
//			
//			
//		}
		
		
		List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		for(int i=0; i<=4; i++) {
			
			checkbox.get(i).click();
			
			
		}
		
		
	
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
