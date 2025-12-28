package swaglagslogin;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class page4 {
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		page1 LOGIN=new page1(driver);
		LOGIN.swaglagsUN(Sh.getRow(0).getCell(0).getStringCellValue());
		LOGIN.swaglagsPWD(Sh.getRow(0).getCell(1).getStringCellValue());
		LOGIN.swaglagsLOGIN();
		Thread.sleep(3000);
		
		
		page2 MAINPAGE=new page2(driver);
		MAINPAGE.swaglagsTEXT(Sh.getRow(0).getCell(2).getStringCellValue());
		MAINPAGE.swaglagsMENU();
		Thread.sleep(3000);
		
		
		page3 LOGOUT=new page3(driver);
		
		LOGOUT.swaglagsLOGOUT();
		Thread.sleep(3000);
		
		driver.quit();
		
		
		
		
		
		
		
	}
	

	

}
