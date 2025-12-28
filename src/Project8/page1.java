package Project8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page1 {
	
	 @FindBy(xpath ="//input[@type='text']" ) private  WebElement UN;
	@FindBy(xpath = "//input[@type='password']") private WebElement PWD;
	@FindBy(xpath = "//input[@type='submit']")private WebElement LOGIN;
	
	 
	
	
	
	page1(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void UN(String username){
		
		UN.sendKeys("standard_user");
		
}
	public void PWD(String password) {
		
		PWD.sendKeys("secret_sauce");
		
	}
	public void LOGIN() {
		
		LOGIN.click();
		
		
	}
	
}
