package Project8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page2 {
	
                 @FindBy(xpath = "//div[@class='app_logo']") private WebElement LOGO;
                 
                 @FindBy(xpath = "(//button[@type='button'])[1]") private WebElement MENU;
                 
	
	
	
	page2(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
//	public void LOGO(String expectedtext) {
//		
//		String actualtext = LOGO.getText();
//		if(expectedtext.equals(actualtext)) {
//			
//			System.out.println("Text is match");
//			
//		}
//		else {
//			
//			System.out.println("Text is different");
//		}
//		}
	
	
	
	public String LOGO() {
		String actualtext = LOGO.getText();
		return actualtext;
		
		
		
	}
	public void MENU() {
		
		MENU.click();
	}
	
	

}
