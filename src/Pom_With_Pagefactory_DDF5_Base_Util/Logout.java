package Pom_With_Pagefactory_DDF5_Base_Util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
	
   @FindBy(xpath = "//a[@id='logout_sidebar_link']")  private	WebElement LOGOUT;
	
	
	Logout(WebDriver driver){
		PageFactory.initElements(driver, this);
		
	}
	
	public void clickLogoutLOGOUTBUTTON() {
		
		LOGOUT.click();
		
	}

}
