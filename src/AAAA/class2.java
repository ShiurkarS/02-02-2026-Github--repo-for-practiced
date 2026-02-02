package AAAA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class class2 {
	
	@FindBy(xpath = "//div[@class='app_logo']") private WebElement LOGO;
	@FindBy(xpath = "(//button[@type='button'])[1]") private WebElement MENU;
	
	
	
	class2(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
//	public  LOGO(String expected) {
//		
//		String actualttext = LOGO.getText();
//		
//		
//		if(actualttext.equals(expected)) {
//			
//			
//			System.out.println("Text is matched");
//			
//		}
//		else {
//			
//			System.out.println("text is not matched");
//		}
//		
//		
//		
//	}
	
	public String logo() {
		
		String actualtext = LOGO.getText();
		
		return actualtext;
		
	}
	public void MENU() {
		
		MENU.click();
	}

}
