package Listbox;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex5_getAllSelected_From_MultiSelectableListbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\Sample5.html");
		driver.manage().window().maximize();
	    Thread.sleep(2000);
	    
	    WebElement value = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
	    
	    Select S=new Select(value);
	    
	    S.selectByVisibleText("IND");
	    S.selectByVisibleText("AUS");
	    S.selectByVisibleText("AME");
//	    
//	    List<WebElement> alloptions = S.getAllSelectedOptions();
	    
//	 for(WebElement S1:alloptions) {
//		 
//		String value2 = S1.getText();
//		
//		System.out.println(value2);
//	
//		 
//	
	   List<WebElement> options = S.getAllSelectedOptions();
	   
	   for(WebElement S22:options) {
		   
		   System.out.println(S22);
		   
	   }
	 
	   
	
	}
	 
	}


