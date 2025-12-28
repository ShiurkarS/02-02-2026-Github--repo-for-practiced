package Project9;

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
		
		page1 login=new page1(driver);
		login.UN(SH.getRow(0).getCell(0).getStringCellValue());
		login.PWD(SH.getRow(0).getCell(1).getStringCellValue());
		login.LOGIN();
		Thread.sleep(3000);
		
		page2 mainpage=new page2(driver);
		mainpage.LOGO(SH.getRow(0).getCell(2).getStringCellValue());
		mainpage.MENU();
		Thread.sleep(3000);
		
		page3 logoutpage=new  page3(driver);
		
		logoutpage.LOGOUT();
		
		
		
		driver.quit();
		
		
		
		
		
		
		
		
	}
	
	

}
