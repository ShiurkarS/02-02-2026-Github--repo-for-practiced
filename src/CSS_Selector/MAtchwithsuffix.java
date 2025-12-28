	package CSS_Selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MAtchwithsuffix {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
//	     driver.findElement(By.cssSelector("[class$='1kbt']")).sendKeys("poiuytfrderghj");
		
		WebElement Username = driver.findElement(By.xpath("[type$=xt]"));
		Username.sendKeys("12345");
		
		
	     
		
		
		
	}

}
