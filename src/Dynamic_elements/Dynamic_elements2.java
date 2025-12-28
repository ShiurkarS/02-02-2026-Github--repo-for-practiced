package Dynamic_elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_elements2{
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("redmi 13c");
		driver.findElement(By.xpath("//button[@class='_2iLD__']")).click();
//		
//		String rating = driver.findElement(By.xpath("((//div[@class='tUxRFH'])[1]//span)[8]")).getText();
//		
//		System.out.println(rating);
		
		
		WebElement rating = driver.findElement(By.xpath("((//div[@class='tUxRFH'])[1]//span)[6]"));
		System.out.println(rating.getText());
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
	}
}

