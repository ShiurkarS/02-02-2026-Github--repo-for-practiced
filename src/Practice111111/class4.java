package Practice111111;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class4 {
	
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx\\");
		Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		class1 LOGIN=new class1(driver);
		LOGIN.Username(SH.getRow(0).getCell(0).getStringCellValue());
		LOGIN.Password(SH.getRow(0).getCell(1).getStringCellValue());
		LOGIN.Login();
		Thread.sleep(3000);
		
		class2 MAINPAGE=new class2(driver);
		MAINPAGE.LOGO(SH.getRow(0).getCell(2).getStringCellValue());
		MAINPAGE.MENU();
		Thread.sleep(3000);
		
		class3 LOGOUT=new class3(driver);
		LOGOUT.logout();
		Thread.sleep(3000);
		
		
	}

}
