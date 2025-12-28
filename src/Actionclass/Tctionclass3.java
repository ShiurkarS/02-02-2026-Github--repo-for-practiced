package Actionclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Tctionclass3{
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//          WebElement moblinks = driver.findElement(By.xpath("(//img[@class='_2puWtW _3a3qyb'])[2]"));
//		
//		Actions act=new Actions(driver);
//		
//		act.moveToElement(moblinks).click().perform();
		
		
		
		
		
		
		
		
		WebElement moblinks = driver.findElement(By.xpath("(//a[@class='_1ch8e_'])[2]"));
		Actions Act=new Actions(driver);
		
		Act.moveToElement(moblinks).click().perform();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}