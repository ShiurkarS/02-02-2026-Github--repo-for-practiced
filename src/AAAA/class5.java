
package AAAA;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class5 {
	
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx\\");
		Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		class1 loginpage=new class1(driver);
		loginpage.username(SH.getRow(0).getCell(0).getStringCellValue());
		loginpage.password(SH.getRow(0).getCell(1).getStringCellValue());
		loginpage.loginpage();
		Thread.sleep(2000);
		
		
		
		class2 mainpage=new class2(driver);
		mainpage.LOGO(SH.getRow(0).getCell(2).getStringCellValue());
		mainpage.MENU();
		Thread.sleep(2000);
		
		class3 logout=new class3(driver);
		logout.logout();
		Thread.sleep(2000);
		
		
		
		
	}
	

}
