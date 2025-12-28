package Framework2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_with_pagefactory2 {
	
              @FindBy(xpath = "//div[@class='app_logo']") private	WebElement LOGO;
         @FindBy(xpath = "//button[@type='button']") private WebElement MENU;
                             
                             
     public pom_with_pagefactory2(WebDriver driver){
    	
    	PageFactory.initElements(driver, this);
                            	 
    }
     
     public String pom_with_pagefactory2logo1() {
    	 
    	 String actualtext = LOGO.getText();
    	 return actualtext;
    	 
    	 
    	 
     }
    
    
//    public void logo(String expectedtextddf) {
//    	
//    	
//    	String actualtext = LOGO.getText();
////    	String expectedtext="Swag Labs";
//    	
//    	if(actualtext.equals(expectedtextddf)) 
//    	{
//    		System.out.println("Text get match");
//    	}
//    	else 
//    	{
//    		System.out.println("Text is not match");
//    	}
//        }
        public void pom_with_pagefactory2menu() {
    	
    	MENU.click();
        }
    
    
    
  
	

}
