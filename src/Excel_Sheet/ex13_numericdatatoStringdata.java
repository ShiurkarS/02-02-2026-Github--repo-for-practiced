package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex13_numericdatatoStringdata {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		

	
	FileInputStream file =new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\numerictostring.xlsx");
	
	Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
	
	String value = Sh.getRow(0).getCell(0).getStringCellValue();
	
	System.out.println(value);
	

}
}