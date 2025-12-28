package Listbox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex8_getSizeOf_AllOptions_from_Listbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
//		driver.findElement(By.xpath("(//a[contains(@role,'button')])[2]")).click();
//		
//		WebElement months = driver.findElement(By.xpath("//select[contains(@id,'month')]"));
//		
//		
//		Select S=new Select(months);
//		
//		List<WebElement> options = S.getOptions();
//		
//		for(WebElement S1:options) {
//			
//			
//			System.out.println(S1.getText());
//			
//		}
		
		
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		
		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
		
		
		Select S=new Select(month);
		
		List<WebElement> alloptions = S.getOptions();
		
		for(WebElement S33:alloptions) {
			
			String S22 = S33.getText();
			
			System.out.println(S22);
			
			
		}
		
		
		
		
		
		
		
		
	}

}
