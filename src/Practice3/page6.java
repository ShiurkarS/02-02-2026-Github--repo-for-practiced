package Practice3;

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

public class page6 extends page6B{
	
	Sheet Sh;

	page1 login;
	page2 mainpage;
	page3 logout;
	int TCID;
	
 
    

	
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
		
		
		
		initializebrowser();
		 login=new page1(driver);
		  mainpage=new page2(driver);
		  logout=new page3(driver);
		
		
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
	
		
		
		 login.page1UN(page6U.getTD("UN"));
		    login.page1PWD(page6U.getTD("PWD"));
		    login.page1LOGIN();
		    Thread.sleep(3000);
		
	}
	
	@Test
	public void getlogotext() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		
	
		TCID=12121;
		
		String Actuallogo = mainpage.page2LOGO();
		String expectedlogo=page6U.getTD(0, 2);
		
		Assert.assertEquals(Actuallogo, expectedlogo,"BOTH RESULT ARE SAME");
		
		mainpage.page2MENU();
		
		Thread.sleep(3000);
		
		
	}
	@AfterMethod
	public void logout(ITestResult S1) throws InterruptedException, IOException {
		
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
