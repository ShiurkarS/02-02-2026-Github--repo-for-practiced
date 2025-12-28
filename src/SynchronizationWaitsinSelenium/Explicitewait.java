package SynchronizationWaitsinSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitewait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[contains(@type,'text')]")).sendKeys("ABC");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("xyz");
		
		
		
		
		WebElement login = driver.findElement(By.xpath("//button[@value=\"1\"]"));
		
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(2));
		
		
		
//          wait.until(ExpectedConditions.elementToBeClickable(login));
//          
//          login.click();
		
		
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(2));
//		
//		wait.until(ExpectedConditions.elementToBeClickable(login));
		
//		login.click();
		
		
          
     
     

		
	
		
		
		
	}

}
