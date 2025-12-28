package Pom_With_Pagefactory_DDF2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logoutpage {
        @FindBy(xpath = "//a[@id='logout_sidebar_link']")  private WebElement	LOGOUT;
                           
                           
       logoutpage(WebDriver driver){
    	   
    	   PageFactory.initElements(driver, this);
    	   
       }
       
       public void logoutlogoutpage() {
    	   LOGOUT.click();
    	   
       }

}
