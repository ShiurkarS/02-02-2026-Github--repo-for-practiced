package Practice2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;


import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class page5U {
	
	public static  String getTD(int rowindex,int colindex) throws EncryptedDocumentException, IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		 Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		String value = Sh.getRow(rowindex).getCell(colindex).getStringCellValue();
		return value;
		
	}
	
	 public static void captureSS(WebDriver driver,int TCID) throws IOException
	 {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshots02-01-2025\\TestCaseID"+TCID+".jpg");
	    FileHandler.copy(src, dest);
	  
 	    
	    
	    
		
		
		
		 
	 }
	 
	 public static String getPFData(String key) throws IOException {
		 FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Propertyfile.properties");
		 Properties p=new Properties();
		 p.load(file);
		String value = p.getProperty(key);
		return value;
		
		 
	 }
	 
	 

}
