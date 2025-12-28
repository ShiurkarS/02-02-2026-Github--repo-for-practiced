package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex4_getSeletedOption1_from_singleSelectableListbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\Sample5.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement value = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
		Select s=new Select(value);
		
		s.selectByVisibleText("IND");
		s.selectByVisibleText("AUS");
		
		
		Thread.sleep(2000);
		
//	     String text = s.getFirstSelectedOption().getText();
//	     System.out.println(text);
//		
		
		
		System.out.println(s.getFirstSelectedOption().getText());
		
		
		
		
		
		
	}

}
