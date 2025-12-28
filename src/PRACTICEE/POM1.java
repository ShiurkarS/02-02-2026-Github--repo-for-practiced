package PRACTICEE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class POM1 {
	
	
	@FindBy(xpath = "//input[@id='user-name']")private WebElement UN;
	@FindBy(xpath = "//input[@id='password']")private WebElement PWD;
	@FindBy(xpath = "//input[@id='login-button']")private WebElement LOGIN;
	
	POM1(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void swaglabsUN(String username) {
		
		UN.sendKeys(username);
		
		
		
		
	}
	public void swaglabsPWD(String password) {
		
		PWD.sendKeys(password);
		
	}
	
	public void swaglabsLOGIN() {
		
		LOGIN.click();
		
		
	}
	

}
