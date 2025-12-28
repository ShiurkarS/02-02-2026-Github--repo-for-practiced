package PRACTICEE;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class POM4T extends POM4B{
	
	Sheet SH ;
	
//	WebDriver driver;
	POM1 LOGIN;
	POM2 MAINPAGE;
	POM3 LOGOUT;
	
	int TCID;
	
	
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\24rdDec2024.xlsx");
//		 SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		 
		 
		
//		 driver=new FirefoxDriver();
//		driver.get("https://www.saucedemo.com/");
//		driver.manage().window().maximize();
//		Thread.sleep(3000);
		
		 initializebrowser();
		 LOGIN=new POM1(driver);
		 MAINPAGE=new POM2(driver);
		 LOGOUT=new POM3(driver);
		
		
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, IOException {
		
		LOGIN.swaglabsUN(POM4U.getTDPF("UN"));
		LOGIN.swaglabsPWD(POM4U.getTDPF("PWD"));
		LOGIN.swaglabsLOGIN();
		Thread.sleep(3000);
		
	}
	
	@Test
	public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		TCID=001;
		
		
		String actualtext = MAINPAGE.swaglabsLOGO();
		String expectedtext=POM4U.getTD(0, 2);
		
		
		Assert.assertEquals(actualtext, expectedtext,"text is match");
		
		
		MAINPAGE.swaglabsMENU();
		Thread.sleep(3000);
		
	}
	@AfterMethod
	public void logout(ITestResult S1) throws InterruptedException, IOException {
		
		if(S1.getStatus()==ITestResult.FAILURE) {
			
			POM4U.getSS(driver, TCID);
			
		}
		
		LOGOUT.swaglabsLOGOUT();
		Thread.sleep(3000);
		
		
	}
	@AfterClass
	public void quitbrowser() {
		
		driver.quit();
		
		
	}

}
