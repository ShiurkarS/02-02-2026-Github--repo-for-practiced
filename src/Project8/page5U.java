package Project8;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.FileHandler;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class page5U {
	
	public static String GetTD(int rowindex,int columnindex) throws EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		 Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		 String value = SH.getRow(rowindex).getCell(columnindex).getStringCellValue();
		 return value;
		 
		 }
	
	public static void getSS(WebDriver driver,int TCID) throws IOException {
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshots8\\Test case ID"+TCID+".jpg");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
		
	}
	
	public static String getTDPF(String key) throws IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\src\\Project8\\propertyfileforproject8");
		Properties P=new Properties();
		P.load(file);
		 String value = P.getProperty(key);
		return value;
		
	
		
		
		
		
	}

}
