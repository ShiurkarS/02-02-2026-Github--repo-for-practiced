package Listbox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex6_SizeOf_getAllSelected_From_MultiSelectableListbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\Sample5.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement country = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
		
		Select S=new Select(country);
		
		S.selectByVisibleText("IND");
		S.selectByVisibleText("AUS");
		S.selectByVisibleText("PAK");
		
		Thread.sleep(2000);
		
//		List<WebElement> value = S.getAllSelectedOptions();
		
//		System.out.println(value.size());
		
				
//		for(WebElement S1:value) {
//			
//			String xxx = S1.getText();
//			
//			System.out.println(xxx);
//			
//			
//			
//			}
		
//		System.out.println(value.size());
		
		
		
		List<WebElement> value = S.getAllSelectedOptions();
		
		for(WebElement S1:value) {
			
			String XX = S1.getText();
			
			System.out.println(XX);
			
			
		}
		
		
		
		System.out.println(value.size());
		
		
		
		
		
		
		
		
		
		
	}
}
