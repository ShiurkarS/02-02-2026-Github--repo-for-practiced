package Listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ex1_SelectOption2_From_MultiSelectableListbox {
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("F:\\html for listbox\\Sample1.html");
		driver.manage().window().maximize();
		
		WebElement country = driver.findElement(By.xpath("//select[@multiple=\"true\"]"));
		
		Select S=new Select(country);
		
		S.selectByVisibleText("IND");
		S.selectByVisibleText("PAK");
		S.selectByIndex(4);
		
		
		
		
		
		
		
		
	}

}
