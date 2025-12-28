package Webelements_and_itsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex7_isdisplayed {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
//		boolean logo = driver.findElement(By.xpath("//img[contains(@class,'fb_logo _8ilh img')]")).isDisplayed();
//		
//		System.out.println(logo);
//		
//		if(logo) {
//			
//			System.out.println("logo is selected");
//		}
//		else {
//			System.out.println("logo is  not selected");
//		}
		
		
		boolean value = driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']")).isDisplayed();
		
	   System.out.println(value);
		
		if(value) {
			
			System.out.println("value is selected");
			
		}
		else {
			System.out.println("value is not selected");
		}
		

		
		
	}

}
