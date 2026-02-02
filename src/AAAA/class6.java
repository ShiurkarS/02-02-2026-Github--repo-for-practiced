package AAAA;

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

import Practice.page6u;

public class class6 extends class6B{
	
	class1 loginpage;
	class2 mainpage;
	class3 logout;
	
	Sheet SH;
	
	
	
	@BeforeClass
	public void oprnbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
		
		
	     initializebrowser();
		 loginpage=new class1(driver);
		 mainpage=new class2(driver);
		 logout=new class3(driver);
		
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, IOException {
		
		
		loginpage.username(class6U.getTDPF("UN"));
		loginpage.password(class6U.getTDPF("PWD"));
		loginpage.loginpage();
		Thread.sleep(2000);
		
	}
	@Test
	public void mainpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		String actualtext = mainpage.logo();
		String expectedtext=class6U.getTD(0, 2);
		Assert.assertEquals(actualtext, expectedtext,"Both are same");
		mainpage.MENU();
		Thread.sleep(2000);
		
	}
	@AfterMethod
	public void logout() throws InterruptedException {
		
		
		logout.logout();
		Thread.sleep(2000);
	}
	@AfterClass
	public void quitbrowser() {
		
		driver.quit();
		
	}

}
