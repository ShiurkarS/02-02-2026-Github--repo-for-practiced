package Practice111111;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class class3 {
	
	@FindBy(xpath = "(//a[@class='bm-item menu-item'])[3]") private WebElement LOGOUT;
	
	class3(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void logout() {
		
		LOGOUT.click();
		
	}

}
