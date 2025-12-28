package Practice6;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class page5 extends page6B {
	

	page1 login;
	page2 mainpage;
	page3 logout;
	int TCID;
	

	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException {
		
		
		
		
		 initializebrowser();
		 
		 login=new page1(driver);
		 mainpage=new page2(driver);
		 logout=new page3(driver);
		
		
	}
	@BeforeMethod
	public void swaglagslogin() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		login.UN(page6U.getTD(0, 0));
		login.PWD(page6U.getTD(0, 1));
		login.LOGIN();
		Thread.sleep(3000);
		
	}
	@Test
    public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		TCID=7867;
		
	    mainpage.TEXT(page6U.getTD(0, 1));
		mainpage.MENU();
		Thread.sleep(3000);
    	
    }
	@AfterMethod
	public void logout(ITestResult S1) throws InterruptedException, IOException {
		
		if(S1.getStatus()==ITestResult.FAILURE) {
			
			page6U.getSS(driver, TCID);
			
		}
		
	
		
		
		logout.LOGOUT();
		Thread.sleep(3000);
		
	}
	@AfterClass
	public void quitbrowser() {
		
		driver.quit();
		
		
	}

}
