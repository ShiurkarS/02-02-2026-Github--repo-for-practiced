package Practice;

import org.apache.poi.poifs.crypt.temp.AesZipFileZipEntrySource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class page2 {
	
          @FindBy(xpath = "//div[@class='app_logo']") private WebElement TEXT;
          
          @FindBy(xpath = "//button[@type='button']") private WebElement MENU;
          
          page2(WebDriver driver){
        	  
        	  PageFactory.initElements(driver, this);
        	  
          }
          
          public String page2TEXT() {
        	  String actualtext = TEXT.getText();
        	  return actualtext;
        	  
          }
          
//          public void page2TEXT(String logotext) {
//        	  String actualtext = TEXT.getText();
//        	  String expectedtext=logotext;
//        	  if(actualtext.equals(expectedtext)) {
//        		  
//        		  System.out.println("TEXT MATCH");
//        		  
//        	  }
//        	  else 
//        	  {
//        		  System.out.println("TEXT IS NOT MATCH");
//        	  }
//        	  
//          }
          
          public void page2MENU() {
        	  MENU.click();
          }
          
          

}
