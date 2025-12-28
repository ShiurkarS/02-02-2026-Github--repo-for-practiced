package Listbox;

import org.apache.batik.css.engine.value.svg.TextAnchorManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex3_isMultiple1{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\Sample5.html");
		driver.manage().window().maximize();
	    
		Thread.sleep(2000);
		
		WebElement month = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
//		Select S=new Select(month);
//		
//		boolean value = S.isMultiple();
//		
//		System.out.println(value);
//		
//		if(value) {
//		
//			System.out.println("multiselectable");
//		}
//		else 
//		{
//			
//			System.out.println("singleselectable");
//			
//		}
		
		
		Select s=new Select(month);
		boolean value = s.isMultiple();
		
		System.out.println(value);
		
		
		if(value) {
			
			System.out.println("Given list is multiselectable");
			
		}
		else {
			
			System.out.println("Given list not multiselectable");
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
}