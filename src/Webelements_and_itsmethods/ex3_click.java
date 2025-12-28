package Webelements_and_itsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex3_click {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement Create = driver.findElement(By.xpath("(//a[contains(@role,'button')])[2]"));
		
		Create.click();
		
		driver.findElement(By.xpath("(//input[contains(@type,'text')])[1]")).sendKeys("Shubham");
		
		
		
	
		

		
		
	}

}
