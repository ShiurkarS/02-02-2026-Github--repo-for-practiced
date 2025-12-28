package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex2_DeSelectOption2_From_MultiSelectableListbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\sample4.html");
		driver.manage().window().maximize();
		
		WebElement NAMES = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
		Thread.sleep(2000);
		
		Select S=new Select(NAMES);
		
		S.selectByVisibleText("SHUBHAM");
		S.selectByVisibleText("AMAN");
		S.selectByVisibleText("ANURAG");
		S.selectByVisibleText("PRASHEEL");
		
		Thread.sleep(2000);
		
		
		S.deselectAll();
		
		
	
		
		
		
		
		
		
	}

}
