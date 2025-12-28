package Pom_With_Pagefactory_DDF5_Base_Util;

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
  
  public void inpmainpageUSERNAME(String username) {
	  UN.sendKeys(username);
  }
  
  public void inpmainpagePASSWORD(String password) {
	  PWD.sendKeys(password);
  }
  
  public void clickmainpageLOGINBUTTON() {
	  LOGIN.click();
  }
   
	

}
