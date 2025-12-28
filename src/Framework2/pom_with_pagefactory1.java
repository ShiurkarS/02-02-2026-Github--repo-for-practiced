package Framework2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_with_pagefactory1 {
	
                         @FindBy(xpath = "//input[@type='text']") private WebElement  UN;
                         @FindBy(xpath = "//input[@type='password']") private WebElement  PWD;
                         @FindBy(xpath = "//input[@id='login-button']") private WebElement  LOGIN;
                         
      public pom_with_pagefactory1(WebDriver driver) {
    	  
    	  PageFactory.initElements(driver, this);
    	  
      }
      
      public void pom_with_pagefactory1username(String usernameddf) 
      {
    	  
    	  
    	  UN.sendKeys(usernameddf);
      }
      
      public void pom_with_pagefactory1password(String passwordddf) 
      {
    	  PWD.sendKeys(passwordddf);
      }
      
      public void pom_with_pagefactory1click()
      {
    	  LOGIN.click();
      }
      
    
      
      
      
    	 
     }


