package PRACTICEE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM2 {
	
	
	@FindBy(xpath = "//div[@class='app_logo']")private WebElement LOGO;
	@FindBy(xpath = "//button[@id='react-burger-menu-btn']")private WebElement MENU;
	
	POM2(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public String swaglabsLOGO() {
		
		String actualtext = LOGO.getText();
		
		return actualtext;
		
		
		
		
		
//		if(expectedtext.equals(actualtext)) {
//			
//			System.out.println("logo gets matched");
//			
//		}
//		else {
//			
//			System.out.println("Logo is not match");
//		}
		
	}
	
	public void swaglabsMENU() {
		
		MENU.click();
	}

}
