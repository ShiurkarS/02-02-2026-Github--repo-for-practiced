package Project8;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page4 {
	
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		page1 LOGIN=new page1(driver);
		LOGIN.UN(SH.getRow(0).getCell(0).getStringCellValue());
		LOGIN.PWD(SH.getRow(0).getCell(1).getStringCellValue());
		LOGIN.LOGIN();
		
		Thread.sleep(3000);
		
		
		page2 MAINPAGE=new page2(driver);
		MAINPAGE.LOGO(SH.getRow(0).getCell(2).getStringCellValue());
		MAINPAGE.MENU();
		Thread.sleep(3000);
		
		page3 LOGOUTPAGE=new page3(driver);
		LOGOUTPAGE.LOGOUT();
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		
		
		
	}
	
	

}
