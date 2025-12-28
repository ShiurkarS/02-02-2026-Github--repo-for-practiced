package Pom_With_Pagefactory_DDF5_Base_Util;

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

public class Test2 {
	Mainpage login;
	MenuPage mainpage;
	Logout logout;
	WebDriver driver;
	Sheet Sh;
	
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		 Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		 login=new Mainpage(driver);
		 mainpage=new MenuPage(driver);
		 logout=new Logout(driver);
		
		
		
		
	}
	@BeforeMethod
	public void login() throws InterruptedException {
		
		login.inpmainpageUSERNAME(Sh.getRow(0).getCell(0).getStringCellValue());
		login.inpmainpagePASSWORD(Sh.getRow(0).getCell(1).getStringCellValue());
		login.clickmainpageLOGINBUTTON();
		Thread.sleep(5000);
		
		
	}
	@Test
	public void verifylogo() throws InterruptedException {
		String actualtext = mainpage.logomenupage();
		String expectedtext=Sh.getRow(0).getCell(2).getStringCellValue();
		Assert.assertEquals(actualtext, expectedtext,"TEXT IS NOT MATCH");
		Thread.sleep(4000);
		
		mainpage.clickMenuPageMENUBUTTON();
		
	
		
	}
	@AfterMethod
	public void logout() throws InterruptedException {
		
	logout.clickLogoutLOGOUTBUTTON();
	Thread.sleep(5000);
		
		
	}
	@AfterClass
	public void quitapplicatioan() {
		driver.quit();
		
	}

}
