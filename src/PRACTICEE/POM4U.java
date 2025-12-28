package PRACTICEE;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class POM4U {
	
	
	public static String getTD(int rowindex, int columnindex) throws EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\24rdDec2024.xlsx");
		 Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		 String value = SH.getRow(rowindex).getCell(columnindex).getStringCellValue();
		 return value;
		 
	}
	
	public static void getSS(WebDriver driver ,int TCID) throws IOException {
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\shubham shiurkar\\Pictures\\Screenshots");
		FileHandler.copy(src, dest);
		
		
	}
	
	public static String getTDPF(String key) throws IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\src\\PRACTICEE\\Propertyyfile");
		Properties p=new Properties();
		p.load(file);
		String value = p.getProperty(key);
		return value;
		
		
		
	}
	
	
	
	

}
