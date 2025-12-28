package Pom_With_Pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Mainpage {
       @FindBy(xpath = "//input[@type='text']") private	WebElement UN;
   @FindBy(xpath = "//input[@type='password']")   private WebElement PWD;
  @FindBy(xpath = "//input[@id='login-button']")    private WebElement LOGIN;
  
        Mainpage(WebDriver driver){
	  PageFactory.initElements(driver, this);
  }
  
  public void USERNAME() {
	  UN.sendKeys("standard_user");
  }
  
  public void PASSWORD() {
	  PWD.sendKeys("secret_sauce");
  }
  
  public void LOGINBUTTON() {
	  LOGIN.click();
  }
   
	

}
