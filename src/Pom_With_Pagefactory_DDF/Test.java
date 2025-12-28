package Pom_With_Pagefactory_DDF;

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
		
		Mainpage x=new Mainpage(driver);
		String UN = Sh.getRow(0).getCell(0).getStringCellValue();
		
	    x.inpmainpageUSERNAME(UN);
	    String PWD = Sh.getRow(0).getCell(1).getStringCellValue();
	    
	    x.inpmainpagePASSWORD(PWD);
	    x.clickmainpageLOGINBUTTON();
	    
		
		Thread.sleep(5000);
		
		
		MenuPage xx=new MenuPage(driver);
		String LOGO = Sh.getRow(0).getCell(2).getStringCellValue();
		
		xx.logoMenuPageTEXT(LOGO);
		
		xx.clickMenuPageMENUBUTTON();
		
		Thread.sleep(5000);
		
		Logout XXX=new Logout(driver);
		XXX.clickLogoutLOGOUTBUTTON();
		
		
	}

}
