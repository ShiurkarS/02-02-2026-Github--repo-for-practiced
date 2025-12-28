package Webelements_and_itsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_6_isenable {
	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		boolean button = driver.findElement(By.xpath("//button[contains(@value,'1')]")).isEnabled();
		
		System.out.println(button);
		
		
		if(button) {
			
			System.out.println("button is enabled");
			
		}
		else {
			
			System.out.println("button is disabled");
		}
		
	}

}
