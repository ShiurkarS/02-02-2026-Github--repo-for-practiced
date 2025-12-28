package Practice3;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.PageFactoryFinder;

public class page1 {
	
	 @FindBy(xpath = "//input[@type='text']") private WebElement UN;
     @FindBy(xpath = "//input[@type='password']") private WebElement PWD;
	@FindBy(xpath = "//input[@type='submit']")  private WebElement LOGIN;
	 
	
	page1(WebDriver driver){
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void page1UN(String username) {
		UN.sendKeys(username);
		
	}
	public void page1PWD(String password) {
		PWD.sendKeys(password);
	}
	
	public void page1LOGIN() {
		LOGIN.click();
	}

}
