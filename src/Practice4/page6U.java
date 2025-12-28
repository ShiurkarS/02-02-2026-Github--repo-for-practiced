package Practice4;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Reader;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class page6U {
	
	
	 
	
	private static final Reader File = null;
	public static String getTD(int rowindex,int colindex) throws EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx\\");
		Sheet  Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		String value = Sh.getRow(rowindex).getCell(colindex).getStringCellValue();
		return value;
		
		

		
		
		
	      
	     
	}
	
	public static void getSS(WebDriver driver,int TCID) throws IOException {
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Screenshot4\\TestcaseID"+TCID+".jpg");
		FileHandler.copy(src, dest);
		
		
		
	}
public static String getTDD(String key) throws IOException {
	
	FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\eclipse-workspace\\Project11\\Propertyfile.properties");
	Properties p=new Properties();
	p.load(file);
	String value = p.getProperty(key);
	return value;
	
	
	
	
	 
	
	
	
	
		
		
		
	}
	
	

}
