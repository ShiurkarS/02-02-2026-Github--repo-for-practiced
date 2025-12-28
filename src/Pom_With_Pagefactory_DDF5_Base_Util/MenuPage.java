package Pom_With_Pagefactory_DDF5_Base_Util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MenuPage {
	@FindBy(xpath = "//div[@class='app_logo']") private WebElement  TEXT;
    @FindBy(xpath = "//button[@type='button']") private  WebElement Menu;
	
    
    MenuPage(WebDriver driver){
    	PageFactory.initElements(driver, this);
    }
    
    public String  logomenupage() {
    	String actualtext = TEXT.getText();
    	return actualtext;
    	
    	
    }

    

//    public void logoMenuPageTEXT(String logo1) {
//    	String actualtext = TEXT.getText();
//    	
//    	String expectedtext=logo1;
//    	
//    	if(actualtext.equals(expectedtext)) 
//    	{
//    		
//    		System.out.println("TEXT GET MATCH");
//    		
//    	}
//    	else 
//    	{
//    		System.out.println("TEXT IS NOT MATCH");
//    	}
//    	
//    }
    public void clickMenuPageMENUBUTTON() {
    	Menu.click();
    }

}
