package Practice3;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class page5 {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx\\");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(3000);
		
		
		page1 login=new page1(driver);
	    login.page1UN(Sh.getRow(0).getCell(0).getStringCellValue());
	    login.page1PWD(Sh.getRow(0).getCell(1).getStringCellValue());
	    login.page1LOGIN();
	    Thread.sleep(3000);
	    
	    page2 mainpage=new page2(driver);
		mainpage.page2LOGO(Sh.getRow(0).getCell(2).getStringCellValue());
		mainpage.page2MENU();
		Thread.sleep(3000);
		
		page3 logout=new page3(driver);
		logout.page3LOGOUT();
		Thread.sleep(3000);
		Thread.sleep(3000);
		
		 
	    
		
	}

}
