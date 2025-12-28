package Dynamic_elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		
		//WebElement create = driver.findElement(By.xpath("//a[contains(@id,'u_0_0')]"));//We can handled dynamic element using contains
//		WebElement create = driver.findElement(By.partialLinkText("Create new"));We can handled dynamic element using partial link text
//		create.click();
		
		
		
//		driver.findElement(By.xpath("a[contains(text(),'Create new')]"));We can handled dynamic element using contains text
		
		
//		driver.findElement(By.xpath("(//div[@class='_6ltg']//child::*)[2]"));We can handled dynamic element using Axes
		
		
		
		
		
		
		
		
		
	}

}
