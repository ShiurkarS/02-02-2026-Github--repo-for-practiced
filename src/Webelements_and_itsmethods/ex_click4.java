package Webelements_and_itsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ex_click4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		String create = driver.findElement(By.xpath("(//a[contains(@role,'button')])[2]")).getText();
		
		System.out.println(create);
		
		
		
	}

}
