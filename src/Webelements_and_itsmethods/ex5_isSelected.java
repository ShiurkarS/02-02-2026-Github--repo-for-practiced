package Webelements_and_itsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex5_isSelected {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		WebElement click = driver.findElement(By.xpath("(//a[contains(@role,'button')])[2]"));
		
		click.click();
		
//		boolean result = driver.findElement(By.xpath("(//input[contains(@type,'radio')])[1]")).isSelected();
//		
//		System.out.println(result);
//		
//		
//		if(result) {
//			
//			System.out.println("result is selected ");
//			
//		}
//		else {
//		
//			System.out.println("result is not selected");
//		}
		
		boolean result = driver.findElement(By.xpath("//select[@name='birthday_month']")).isSelected();
		
		System.out.println(result);
		
		if(result) {
			
		System.out.println("Button is selected");
			
		
		}
		else {
			System.out.println("Button is not selected");
		}
		
			
	}

}
