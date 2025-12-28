package Collection;

import javax.print.attribute.standard.JobOriginatingUserName;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1_Arraylist{
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		WebElement UN = driver.findElement(By.xpath("//input[@type='text']"));
		
//		UN.sendKeys("SHUBHAM");
//		UN.isDisplayed();
//		UN.isSelected();
//		UN.clear();
//		UN.click();
//		UN.isEnabled();
		@Nullable
		String shubham = UN.getAttribute("value");
		System.out.println(shubham);
		
	
		
		
	   
		
		
		
		
		

		
		
		
	
		
		

		
		
		
		
		
		
		
		
		
		
	      
	      
	      
	      }
}