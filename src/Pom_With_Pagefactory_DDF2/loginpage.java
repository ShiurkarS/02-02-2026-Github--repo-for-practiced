package Pom_With_Pagefactory_DDF2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {

	 @FindBy(xpath = "https://www.saucedemo.com/")  private WebElement UN;
	 
     @FindBy(xpath = "//input[@type='password']") private  WebElement PWD;
     
   @FindBy(xpath = "//input[@type='submit']") private  WebElement CLICK;
   
   loginpage(WebDriver driver){
	   
	   PageFactory.initElements(driver, this);	
   }
	   
	   public void inploginpageusername()
	   {
		    UN.sendKeys("standard_user");
		  
		  }
	   public void inploginpagepassword() {
		   
		   PWD.sendKeys("secret_sauce");
		   
	   }
	   
	   public void clickloginpageclick()  {
		   
		   CLICK.click();
		   
		
		   
	   }
	   
	   

     
	 
	
}
