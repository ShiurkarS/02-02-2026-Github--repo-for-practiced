package Pom_With_Pagefactory_DDF3;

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
	Sheet Sh;
	WebDriver driver;
	
	
	
	
	
	@BeforeClass
	public void openbrowser() throws EncryptedDocumentException, IOException, InterruptedException{
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		
		 Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		 driver=new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		
		Thread.sleep(5000);
		
		 login=new Mainpage(driver);
		 mainpage=new MenuPage(driver);
	     logout=new Logout(driver);
		
		
		
	}
	@BeforeMethod
	public void logintoapp() throws InterruptedException {
		login.inpmainpageUSERNAME(Sh.getRow(0).getCell(0).getStringCellValue());
		login.inpmainpagePASSWORD(Sh.getRow(0).getCell(1).getStringCellValue());
		login.clickmainpageLOGINBUTTON();
		Thread.sleep(5000);
	}
	@Test
	public void verifylogo() throws InterruptedException {
//     	mainpage.logoMenuPageTEXT(Sh.getRow(0).getCell(2).getStringCellValue());
		String actuallogotext = mainpage.logomenupage();
		String expectedlototext= Sh.getRow(0).getCell(2).getStringCellValue();
		Assert.assertEquals(actuallogotext, expectedlototext,"failed both resultes are different");
	
		mainpage.clickMenuPageMENUBUTTON();
		Thread.sleep(5000);
		
		
	}
	@AfterMethod
    public void logoutfromapplication() {
    	logout.clickLogoutLOGOUTBUTTON();
    	
    }
	@AfterClass
    public void closebrowser() {
		driver.quit();
    	
    }

}
