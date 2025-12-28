package Pom_With_Pagefactory_DDF5_Base_Util;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		
		Mainpage login=new Mainpage(driver);
		String UN = Sh.getRow(0).getCell(0).getStringCellValue();
		
		login.inpmainpageUSERNAME(UN);
	    String PWD = Sh.getRow(0).getCell(1).getStringCellValue();
	    
	    login.inpmainpagePASSWORD(PWD);
	    login.clickmainpageLOGINBUTTON();
	    
		
		Thread.sleep(5000);
		
		
		MenuPage mainpage=new MenuPage(driver);
		String LOGO = Sh.getRow(0).getCell(2).getStringCellValue();
		
		mainpage.logoMenuPageTEXT(LOGO);
		
		mainpage.clickMenuPageMENUBUTTON();
		
		Thread.sleep(5000);
		
		Logout logout=new Logout(driver);
		logout.clickLogoutLOGOUTBUTTON();
		
		
	}

}
