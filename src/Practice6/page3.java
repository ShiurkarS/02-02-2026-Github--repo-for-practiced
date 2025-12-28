package Practice6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;


public class page3 {
	
	  @FindBy(xpath = "//a[contains(text() ,\"Logout\")]") private WebElement LOGOUT;
	  
	   page3(WebDriver driver){
    	   
	    	  PageFactory.initElements(driver, this);
	    	   
	       }
	  
	  
	  
	  public void LOGOUT() {
		  
		  LOGOUT.click();
	  }
	

}
