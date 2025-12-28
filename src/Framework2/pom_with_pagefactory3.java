package Framework2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pom_with_pagefactory3 {
	
                    @FindBy(xpath = "//a[@id='logout_sidebar_link']") private  WebElement LOGOUT;
                    
                    
     pom_with_pagefactory3(WebDriver driver){               
    	 
    	 PageFactory.initElements(driver, this);
     }
     
     
     public void pom_with_pagefactory3logout() {
    	 LOGOUT.click();
     }

}
