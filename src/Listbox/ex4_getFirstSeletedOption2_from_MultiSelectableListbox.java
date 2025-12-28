package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex4_getFirstSeletedOption2_from_MultiSelectableListbox {
	
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\Sample5.html");
		driver.manage().window().maximize();
		
		WebElement value = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
		Select S=new Select(value);
		
		boolean XXX = S.isMultiple();
		
		System.out.println(XXX);
		
		if(XXX) {
			
			System.out.println("listbox is multiselectable");
			
		}
		else {
			
			System.out.println("listbox is not multiselectable");
		}
		
		
		
		
		
		
	}

}
