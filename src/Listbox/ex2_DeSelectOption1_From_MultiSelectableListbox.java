package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex2_DeSelectOption1_From_MultiSelectableListbox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\sample2.html");
		driver.manage().window().maximize();
		WebElement month = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
		Select S=new Select(month);
		
		S.selectByVisibleText("IND");
		S.selectByVisibleText("AUS");
		S.selectByVisibleText("RUS");
		
		Thread.sleep(3000);
		
		
		
		S.deselectByVisibleText("IND");
		S.deselectByVisibleText("AUS");
		S.deselectByVisibleText("RUS");
		
		
		
	
	}

}
