package Practice111111;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class class5 extends class5B {

//	Sheet SH ;
	WebDriver driver;
	class1 LOGIN;
	class2 MAINPAGE;
	class3 LOGOUT;
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
		
		
		
		initializebrowser();
		 LOGIN=new class1(driver);
		  MAINPAGE=new class2(driver);
		 LOGOUT=new class3(driver);
		
		
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, IOException {
		
		
		LOGIN.Username(class6U.getTDPF("UN"));
		LOGIN.Password(class6U.getTDPF("PWD"));
		Thread.sleep(3000);
		
	}
	@Test
	public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
	     String actualtext = MAINPAGE.LOGO();
	     String expectedtext=class6U.getTD(0, 2);
	     
	     Assert.assertEquals(actualtext, expectedtext,"Text get matched");
	     
		MAINPAGE.MENU();
		Thread.sleep(3000);
		
	}
	@AfterMethod
	public void menupage() throws InterruptedException {
		
	
		LOGOUT.logout();
		Thread.sleep(3000);
		
		
	}
	@AfterClass
	public void logout() {
		
		
		driver.quit();
		
		
	}
}
