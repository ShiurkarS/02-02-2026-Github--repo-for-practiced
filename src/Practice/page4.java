package Practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

public class page4 {
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(2000);
		
		
		page1 login=new page1(driver);
		String username = Sh.getRow(0).getCell(0).getStringCellValue();
		
		login.page1UN(username);
		
		String password = Sh.getRow(0).getCell(1).getStringCellValue();
		login.page1PWD(password);
		
		login.page1LOGIN();
		Thread.sleep(2000);
		
		page2 mainpage=new page2(driver);
		
		String text = Sh.getRow(0).getCell(2).getStringCellValue();
		mainpage.page2TEXT();
		mainpage.page2MENU();
		Thread.sleep(2000);
		
		page3 logout=new page3(driver);
		logout.page3LOGOUT();
		
		driver.quit();
		
		
		
	}

}
