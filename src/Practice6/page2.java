package Practice6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class page2 {
	
	 @FindBy(xpath = "//div[text()='Swag Labs']") private  WebElement TEXT;
	 @FindBy(xpath = "(//button[@type='button'])[1]") private  WebElement MENU;
	 
	   page2(WebDriver driver){
    	   
	    	  PageFactory.initElements(driver, this);
	  }
	   
	   
	   public void text() {
		   
	   }
	
	
//	 public void TEXT(String expectedtext) {
//		 
//		 String actualtext = TEXT.getText();
//		
//		 
//		 if(actualtext.equals(expectedtext)) 
//		 {
//			 System.err.println("text get match");
//			 
//		 }
//		 else {
//			 System.out.println("text is not match");
//		 }
//		 
//		 
//	 }
	 
	 public void MENU() {
		 
		 MENU.click();
		 
	 }
}
