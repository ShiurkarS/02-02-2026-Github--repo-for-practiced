package Pom_With_Pagefactory_DDF2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class mainpage {
	
	            @FindBy(xpath = "//div[@class='app_logo']") private WebElement LOGO;
	             @FindBy(xpath = "//button[@id='react-burger-menu-btn']") private WebElement MENU;
	
	
	mainpage(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void logomainpagelogo() {
		
		String actualresult = LOGO.getText();
		String expectedresult="Swag Lags";
		
		
		if(actualresult.equals(expectedresult)) 
		{
			
			System.out.println("TEXT GET MATCH");
			
		}
		else
		{
			System.out.println("TEXT NOT MATCH");
		}
		
		
		
	}
	       public void menumainpageclick() {
		   MENU.click();
	}

}
