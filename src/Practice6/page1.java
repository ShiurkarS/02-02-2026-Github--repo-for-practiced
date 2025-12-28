package Practice6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import graphql.org.antlr.v4.runtime.tree.xpath.XPath;


public class page1 {
	
       @FindBy(xpath = "(//input[@class='input_error form_input'])[1]") private	WebElement UN;
       @FindBy(xpath = "//input[contains(@type,'password')]") private	WebElement PWD;
       @FindBy(xpath = "//input[@type='submit']") private	WebElement LOGIN;
       
       page1(WebDriver driver){
    	   
    	  PageFactory.initElements(driver, this);
    	   
       }
       
       public void UN(String username) {
    	   
    	   UN.sendKeys(username);
       }
       public void PWD(String password) {
    	   
    	   PWD.sendKeys(password);
       }
       public void LOGIN() {
    	   LOGIN.click();
       }
	

}
