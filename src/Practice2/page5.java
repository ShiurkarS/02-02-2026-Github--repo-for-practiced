package Practice2;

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

public class page5 extends page5B {
	
	Sheet Sh;
//	WebDriver driver;
	page1 login;
	page2 mainpage;
	page3 logout;
	int TCID;
	
	
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
//		 Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
//		 driver=new ChromeDriver();
//		driver.get("https://www.saucedemo.com/");
//		Thread.sleep(3000);
		initializebrowser();
		 login=new page1(driver);
		 mainpage=new page2(driver);
		 logout=new page3(driver);
		
		
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		TCID=001;
		
		
		login.page1UN(page5U.getPFData("UN"));
	
		
		login.page1PWD(page5U.getPFData("PWD"));
		
		login.page1LOGIN();
		Thread.sleep(3000);
		
	}
	@Test
	public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		TCID=101;
		
		String actualtext = mainpage.page2LOGO();
		String expected=page5U.getTD(0, 1);
		
		Assert.assertEquals(actualtext, expected,"Results are same");
		mainpage.page2MENU();
		Thread.sleep(3000);
		
		
	}
	@AfterMethod
	public void logoutpage(ITestResult s1) throws InterruptedException, IOException {
		
		if(s1.getStatus()==ITestResult.FAILURE) 
		{
			page5U.captureSS(driver, TCID);
		}
		logout.page3LOGOUT1();
		Thread.sleep(3000);
		
	}
	@AfterClass
	public void quitbrowser() {
		driver.quit();
		
	}

}
