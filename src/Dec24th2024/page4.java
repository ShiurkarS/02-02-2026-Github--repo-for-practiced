package Dec24th2024;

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
		
		
		page1 login=new page1(driver);
		
		login.swaglagsloginUN(Sh.getRow(0).getCell(0).getStringCellValue());
		login.swaglagsPWD(Sh.getRow(0).getCell(1).getStringCellValue());
		login.swaglagsloginLOGIN();
		Thread.sleep(3000);
		
		page2 mainpage=new page2(driver);
		
		mainpage.swaglagsLOGO(Sh.getRow(0).getCell(2).getStringCellValue());
		mainpage.swaglagsMENU();
		Thread.sleep(3000);
		
		page3 logout=new page3(driver);
		logout.swaglagsLOGOUT();
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
