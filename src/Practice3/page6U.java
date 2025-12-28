package Practice3;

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
import org.openqa.selenium.WebElement;

public class page6U {
	
	public static  String getTD(int rowindex,int colindex) throws EncryptedDocumentException, IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx\\");
		 Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		 String value = Sh.getRow(rowindex).getCell(colindex).getStringCellValue();
		 return value;
		 
		 
		
	}
	
  public static void getSS(WebDriver driver,int TCID) throws IOException {
	  
	 File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	 File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\SS2\\TestcaseID"+TCID+".jpg");
	 org.openqa.selenium.io.FileHandler.copy(src, dest);
	  
  }

  public static String getTD(String key) throws IOException {
	  
	  FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\propertyfile1212");
	  Properties p=new Properties();
	  p.load(file);
	  String value = p.getProperty(key);
	  return value;
	  
	  
	  
	  
  }

}
