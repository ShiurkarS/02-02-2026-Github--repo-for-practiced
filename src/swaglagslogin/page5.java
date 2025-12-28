package swaglagslogin;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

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
	page3 LOGOUT;
	int TCID;
	
	 
	
	 
	@BeforeClass
	public void openbrowser() throws InterruptedException, EncryptedDocumentException, IOException {
		
		     initializebrowser();
			
			 LOGIN=new page1(driver);
			 MAINPAGE=new page2(driver);
			 LOGOUT=new page3(driver);
			
	}
	@BeforeMethod
	    public void loginpage() throws InterruptedException, EncryptedDocumentException, IOException {
		LOGIN.swaglagsUN(page5U.getTDPF("UN"));
		LOGIN.swaglagsPWD(page5U.getTDPF("PWD"));
		LOGIN.swaglagsLOGIN();
		Thread.sleep(3000);
	}
	@Test
	public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		TCID=001;
		
	    String actualresult = MAINPAGE.swaglagsTEXT();
	    String expetedresult = page5U.getTD(0, 2);
	    
	    Assert.assertEquals(actualresult, expetedresult,"Both the result are same");
	    
		MAINPAGE.swaglagsMENU();
	    
		Thread.sleep(3000);
	}
	@AfterMethod
	public void logout(ITestResult S1) throws InterruptedException, IOException {
		if(S1.getStatus()==ITestResult.FAILURE) {
			
			page5U.getSS(driver, TCID);
			
		}
		
		LOGOUT.swaglagsLOGOUT();
		Thread.sleep(3000);
		
	}
	@AfterClass
	public void closebrowser() {
		
		driver.quit();
		
	}
}