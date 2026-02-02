package AAAA;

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

public class class6U {
	
	
	
	public static String getTD(int rowindex, int columnindex) throws EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx\\");
		 Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		 String value = SH.getRow(rowindex).getCell(columnindex).getStringCellValue();
		 return value;
		 
}
	
	public static void getSS(WebDriver driver,int TCID) throws IOException {
		
		File src=new File("C:\\Users\\shubham shiurkar\\Pictures\\Screenshots");
		File dest = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, dest);
	}
	
	public static String getTDPF(String key) throws IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project12duplicate\\propertyfile1212");
		Properties p=new Properties();
		p.load(file);
		String value = p.getProperty(key);
		return value;
		
		
		
		
		
		
		
	}

}
