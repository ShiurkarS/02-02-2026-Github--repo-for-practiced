package Dynamic_elements1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_elements1{
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='lNPl8b']")).sendKeys("iphone16");
		
		
	
//		String rating = driver.findElement(By.xpath("((//div[@class='tUxRFH'])[1]//span)[8]")).getText();
//		System.out.println(rating);
		
		
		
		
		
		
		
		
		
	
		
	}
	
}