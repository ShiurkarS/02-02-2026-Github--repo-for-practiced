package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex1_SelectOption1_From_SingleSelectableListbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
//		driver.findElement(By.xpath("(//a[contains(@role,'button')])[2]")).click();
//		
//		Thread.sleep(2000);
//		
//		WebElement month = driver.findElement(By.xpath("//select[contains(@id,'month')]"));
//		  
//		
//		Select S=new Select(month);
//		
//		S.selectByVisibleText("Mar");
//		S.selectByIndex(3);
//		S.selectByValue("3");
		
		
		
		driver.findElement(By.xpath("(//a[contains(@role,'button')])[2]")).click();
		WebElement month = driver.findElement(By.xpath("//select[contains(@name,'birthday_month')]"));
		
		Select s=new Select(month);
		
		s.selectByIndex(2);
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		}

}
