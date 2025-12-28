package Practice4;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page2 {

	
	        @FindBy(xpath = "//div[@class='app_logo']") private  WebElement GETTEXT;
	        
	      @FindBy(xpath = "//button[@type='button']") private WebElement MENU;
	      
	      page2(WebDriver driver){
	    	  PageFactory.initElements(driver, this);
	    	  
	      }
	      
	      public String page2GETTEXT() {
	    	  String actualtext = GETTEXT.getText();
	    	  return actualtext;
	    	  
	      }
	      
//	      public void page2GETTEXT(String expected) {
//	    	  String actualtext = GETTEXT.getText();
//	    	 
//	    	  
//	    	  if(actualtext.equals(expected)) {
//	    		  
//	    		  System.out.println("TEXT MATCH");
//	    		  
//	    	  }
//	    	  else
//	    	  {
//	    		  System.out.println("Text is not matched");
//	    	  }
//	    	  
//	      }
	      public void page2MENU() {
	    	  MENU.click();
	      }
	        
	
}
