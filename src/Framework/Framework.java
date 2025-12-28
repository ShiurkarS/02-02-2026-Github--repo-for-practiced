package Framework;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Framework {
	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(5000);
		
		String UN = Sh.getRow(0).getCell(0).getStringCellValue();
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys(UN);
		
		
		String PWD = Sh.getRow(0).getCell(1).getStringCellValue();
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(PWD);
		
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
		
		String actualtext = driver.getTitle();
		String expectedtext=Sh.getRow(0).getCell(2).getStringCellValue();
		if(actualtext.equals(expectedtext))
		{
			System.out.println("TEXT MATCH");
		}
		else
		{
			System.out.println("TEXT NOT MATCH");
		}
		
		
		Thread.sleep(5000);
		driver.quit();
		
		
		
		
	}

}
