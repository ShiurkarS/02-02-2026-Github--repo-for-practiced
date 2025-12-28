package Practice4;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


       

public class page5 extends page6B{
	
	
	
	 page1 login;
	 page2 logotext;
	 page3 logout;
	 int TCID;
	 
	 
	 
	 
	 
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
		
	    
		
		
		 initializebrowser();
		 login=new page1(driver);
		 logotext=new page2(driver);
		 logout=new page3(driver);
		 Thread.sleep(3000);
		
		
		
		
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, EncryptedDocumentException, IOException {
		login.page1UN(page6U.getTDD("UN"));
		login.page1PWD(page6U.getTDD("PWD"));
		login.page1LOGIN();
		Thread.sleep(3000);
		
	}
	@Test
	public void menupage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		TCID=001;
		
		String actualtext = logotext.page2GETTEXT();
		String expectedtext=page6U.getTD(0, 2);
		
		Assert.assertEquals(actualtext, expectedtext,"both the results are same");
		
		
		logotext.page2MENU();
		Thread.sleep(3000);
	}
	@AfterMethod
	public void logoutpage(ITestResult S1) throws InterruptedException, IOException {
		if(S1.getStatus()==ITestResult.FAILURE) {
			
			page6U.getSS(driver, TCID);
			
		}
		
		logout.page3LOGOUT();
		Thread.sleep(3000);
		
	}
	@AfterClass
	public void quitbrowser() {
		driver.quit();
		
	}

}
