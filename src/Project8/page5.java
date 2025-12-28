package Project8;

import static org.testng.Assert.assertEquals;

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

public class page5 extends page5B{
	
	page1 LOGIN;
	page2 MAINPAGE;
	page3 LOGOUTPAGE;
	Sheet SH;
	int TCID;
	
	
	
	
	
	

	
	@BeforeClass
	public void openbrowser() throws InterruptedException, EncryptedDocumentException, IOException {
		
	
		
	
		
		
		 initializebrowser();
		 LOGIN=new page1(driver);
		 MAINPAGE=new page2(driver);
		 LOGOUTPAGE=new page3(driver);
		
		
		
	}
	@BeforeMethod
	public void swaglagsloginpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
	
		LOGIN.UN(page5U.getTDPF("UN"));
	
		LOGIN.PWD(page5U.getTDPF("PWD"));
		LOGIN.LOGIN();
		
		Thread.sleep(3000);
		
		
		
	}
	@Test
	public void swaglagsmainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		TCID=001;
		
		
	    
		String actualtext = MAINPAGE.LOGO();
		String expectedtext=page5U.GetTD(0, 2);
		
		
		
		Assert.assertEquals(actualtext, expectedtext,"both texts are different");
		
		MAINPAGE.MENU();
		Thread.sleep(3000);
		
		
	}
	@AfterMethod
	public void swaglagslogoutpage(ITestResult S1) throws InterruptedException, IOException {
		
		if(S1.getStatus()==ITestResult.FAILURE) {
			
			page5U.getSS(driver, TCID);
			
		}
		
		
		LOGOUTPAGE.LOGOUT();
		Thread.sleep(3000);
		
	}
	@AfterClass
	public void quitbrowser() {
		
	driver.quit();
		
		
	}
}