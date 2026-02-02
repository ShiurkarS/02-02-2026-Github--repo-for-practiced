package AAAA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class class1 {
	
	  @FindBy(xpath="//input[@type='text']")private WebElement UN;
	  @FindBy(xpath="//input[@type='password']")private WebElement PWD;
	  @FindBy(xpath="//input[@type='submit']")private WebElement LOGIN;
	  

	
	class1(WebDriver driver){
		
		PageFactory.initElements(driver, this);
	}
	
	public void username(String usernme) {
		
		UN.sendKeys("standard_user");
	}
	
	public void password(String password) {
		
		PWD.sendKeys("secret_sauce");
	}
	
	public void loginpage() {
		
		LOGIN.click();
	}

}
