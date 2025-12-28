package Practice;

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

import Practice2.page5U;

public class page5 extends page5b {
	
	page1 login;
	page2 mainpage;
	page3 logout;
	
	Sheet Sh;
	
	
	int TCID;
	
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		
		initializebrowser();
		 login=new page1(driver);
		 mainpage=new page2(driver);
	     logout=new page3(driver);
	}
	@BeforeMethod
	public void login() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		login.page1UN(page6u.getTD("UN"));
		login.page1PWD(page6u.getTD("PWD"));
		login.page1LOGIN();
		Thread.sleep(2000);
		
		
		
		
	}
	@Test
	public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		TCID=1212;
		
		
		
		String actualtext = mainpage.page2TEXT();
		String expectedtext=page6u.getTD(0, 2);
	Assert.assertEquals(actualtext, expectedtext,"TEXT GET MATCH");
	
	mainpage.page2MENU();
	Thread.sleep(2000);
	
	
		
		
		
	}
	@AfterMethod
	public void logout(ITestResult D1) throws InterruptedException, IOException {
		
		if(D1.getStatus()==ITestResult.FAILURE) {
			
			page6u.getSS(driver, TCID);
			
		}
		
	
	
	
		

		
		logout.page3LOGOUT();
		
		Thread.sleep(2000);
		
	}
	@AfterClass
	public void quitbrowser() {
		driver.quit();
		
	}
	

}
