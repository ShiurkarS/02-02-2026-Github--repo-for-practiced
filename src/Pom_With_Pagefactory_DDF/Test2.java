package Pom_With_Pagefactory_DDF;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		
		Mainpage x=new Mainpage(driver);
		
		
	    x.inpmainpageUSERNAME(Sh.getRow(0).getCell(0).getStringCellValue());
	     
	    
	    x.inpmainpagePASSWORD(Sh.getRow(0).getCell(1).getStringCellValue());
	    x.clickmainpageLOGINBUTTON();
	    
		
		Thread.sleep(5000);
		
		
		MenuPage xx=new MenuPage(driver);
		 
		
		xx.logoMenuPageTEXT(Sh.getRow(0).getCell(2).getStringCellValue());
		
		xx.clickMenuPageMENUBUTTON();
		
		Thread.sleep(5000);
		
		Logout XXX=new Logout(driver);
		XXX.clickLogoutLOGOUTBUTTON();
		
		
	}

}
