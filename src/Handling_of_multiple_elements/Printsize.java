package Handling_of_multiple_elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Printsize {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\HTML practiced\\Checkboxes.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		
//		int allelements = driver.findElements(By.xpath("//input[@type='checkbox']")).size();
//		
//		System.out.println(allelements);
		
		
		System.out.println(driver.findElements(By.xpath("//input[@type='checkbox']")).size());
		
		
		
		
	}

}
