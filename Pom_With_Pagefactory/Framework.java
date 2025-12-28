package Pom_With_Pagefactory;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Framework{
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		FileInputStream file=new FileInputStream("\"C:\\Users\\shubham shiurkar\\Documents\\Book1.xlsx\"");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		
		
		String UN = Sh.getRow(0).getCell(0).getStringCellValue();
	driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(UN);
	
	String PWD = Sh.getRow(0).getCell(1).getStringCellValue();
	driver.findElement(By.xpath("//input[@id='password']")).sendKeys(PWD);
	
	Thread.sleep(5000);
	
	
	driver.findElement(By.xpath("//input[@id='login-button']"));
	
			
		
		
	}
}