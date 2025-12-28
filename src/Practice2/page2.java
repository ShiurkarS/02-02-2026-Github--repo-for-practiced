package Practice2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page2 {
	
    @FindBy(xpath = "//div[@class='app_logo']")  private  WebElement	LOGO;
    
     @FindBy(xpath = "//button[@type='button']") private WebElement MENU;
     
     
     page2(WebDriver driver){
    	 
    	 PageFactory.initElements(driver, this);
    	
    	 
     }
     
     public String page2LOGO() {
    	 String actualtext = LOGO.getText();
    	 return actualtext;
    	 
    	 
    	 
    	 
     
     }

     
//     public void page2LOGO(String logotext) {
//    	 
//    	    String actualtext = LOGO.getText();
//    	   
//    	    
//    	   
//    	    
//            if(actualtext.equals(logotext)) 
//    	    {
//    	    	System.out.println("text match");
//    	    }
//    	    else 
//    	    {
//    	    	System.out.println("text is not match");
//    	    }
    	    
    	    
    	   
    	 
    	    
     
     public void page2MENU() {
	    	MENU.click();
	    	
	    }
	    
     
     

}
