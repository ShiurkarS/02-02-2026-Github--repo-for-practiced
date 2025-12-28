package PRACTICEE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM3 {
	
	@FindBy(xpath = "//a[@id='logout_sidebar_link']")private WebElement LOGOUT;
	
	
	POM3(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void swaglabsLOGOUT() {
		
		LOGOUT.click();
		
		
	}

}
