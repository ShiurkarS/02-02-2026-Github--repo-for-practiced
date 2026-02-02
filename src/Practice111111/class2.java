package Practice111111;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class class2 {
	
	@FindBy(xpath = "//div[@class='app_logo']")private WebElement LOGO;
	@FindBy(xpath = "(//button[@type='button'])[1]")private WebElement MENU;
	
	
	
	class2(WebDriver driver){
		
      PageFactory.initElements(driver, this);
		
	}
	
//	public void LOGO(String Expectedtext) {
//		
//		String actualtext = LOGO.getText();
//		
//		
//		if(actualtext.equals(Expectedtext)) {
//			
//			System.out.println("text is match");
//			
//		}
//		else {
//			
//			System.out.println("text is not match");
//		}
//	}
	
	public String LOGO() {
		
		String actualtext = LOGO.getText();
		return actualtext;
		
		
	}
	
	public void MENU() {
		
		MENU.click();
		
	}

}
