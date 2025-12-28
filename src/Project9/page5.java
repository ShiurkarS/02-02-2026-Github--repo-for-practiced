package Project9;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class page5 {
	
	page1 login;
	page2 mainpage;
	page3 logoutpage;
	Sheet SH;
	WebDriver driver;
	
	
	
	
	
	
	
	
	@BeforeClass
	public void initopenbrowserializebrowser() throws InterruptedException, EncryptedDocumentException, IOException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		 login=new page1(driver);
		
		 mainpage=new page2(driver);
		
		 logoutpage=new  page3(driver);
		

		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		 SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		
		
		
	}
    @BeforeMethod
	public void openloginpage() throws InterruptedException {
    	
    	
		login.UN(SH.getRow(0).getCell(0).getStringCellValue());
		login.PWD(SH.getRow(0).getCell(1).getStringCellValue());
		login.LOGIN();
		Thread.sleep(3000);
		
	}
	@Test
	public void menupage() throws InterruptedException {
		
		
		mainpage.LOGO(SH.getRow(0).getCell(2).getStringCellValue());
		mainpage.MENU();
		Thread.sleep(3000);
		
	}
	@AfterMethod
	public void logoutpage() {
		
	
		
		logoutpage.LOGOUT();
		
	}
	@AfterClass
	public void quitbrowsr() {
		
		
		driver.quit();
		
	}
}
