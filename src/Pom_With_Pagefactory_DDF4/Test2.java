package Pom_With_Pagefactory_DDF4;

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

public class Test2 extends Baseclass{
	
	Mainpage login;
	MenuPage mainpage;
	Logout logout;
	Sheet Sh;

	
	
		
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException {
		
		
		
		
		initializebrowser();
		
	
		 login=new Mainpage(driver);
		 mainpage=new MenuPage(driver);
		logout=new Logout(driver);
	}
	@BeforeMethod
	public void loginpage() throws InterruptedException, EncryptedDocumentException, IOException {
		
		login.inpmainpageUSERNAME(utilityclass.getTD(0, 0));
		login.inpmainpagePASSWORD(utilityclass.getTD(0, 1));
		login.clickmainpageLOGINBUTTON();
		Thread.sleep(5000);
	}
	@Test
	public void verifylogo() throws InterruptedException, EncryptedDocumentException, IOException {
		
//		mainpage.logoMenuPageTEXT(Sh.getRow(0).getCell(2).getStringCellValue());
		String actualtext = mainpage.logomenupage();
		String expected=utilityclass.getTD(0, 2);
		Assert.assertEquals(actualtext, expected,"Text is not match");
		
		mainpage.clickMenuPageMENUBUTTON();
		Thread.sleep(5000);
		
	}
	@AfterMethod
	public void logout() throws InterruptedException {
		logout.clickLogoutLOGOUTBUTTON();
		Thread.sleep(5000);
		
	}
	@AfterClass
	public void quitbrowser() {
		driver.quit();
		
	}
	

}
