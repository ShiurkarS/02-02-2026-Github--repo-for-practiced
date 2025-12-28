package SynchronizationWaitsinSelenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import dev.failsafe.Timeout;

public class Implicite_wait {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.youtube.com/");
//	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
	
	  
	   
	   
	   driver.findElement(By.xpath("(//div[@style='width: 100%; height: 100%; display: block; fill: currentcolor;'])[4]")).click();
	   
	   
	   
	   
	   
	}

}
