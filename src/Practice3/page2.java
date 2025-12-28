package Practice3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page2 {
	
	     @FindBy(xpath = "//div[@class='app_logo']") private WebElement LOGO;
	    @FindBy(xpath = "//button[@type='button']") private  WebElement MENU;
	     
	    
	    page2(WebDriver driver){
	    	
	    	PageFactory.initElements(driver, this);
	    	
	    }
	
	    
	    public String page2LOGO() {
	    	String Actualtext = LOGO.getText();
	    	return Actualtext;
	    	
	    	
	    }
	    
//	    public void page2LOGO(String expecteddtext) {
//	    	String actualtext = LOGO.getText();
//	    	
//	    	
//	    	
//	    	if(actualtext.equals(expecteddtext)) 
//	    	{
//	    		
//	    		System.out.println("TEXT MATCH");
//	    		
//	    	}
//	    	else 
//	    	{
//	    		
//	    		System.out.println("TEXT IS NOT MATCH");
//	    	}
//	    	
//	    }
	    
	    public void page2MENU() {
	    	MENU.click();
	    }

}
