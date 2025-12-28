package Actionclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass5 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement message = driver.findElement(By.xpath("//a[@title='Take a look at Messenger.']"));
		
		Thread.sleep(3000);
		
		
		Actions act=new Actions(driver);
		
		act.moveToElement(message).perform();
		
		
		
		
		
		
		
		
		
		
		
	
	}

}
