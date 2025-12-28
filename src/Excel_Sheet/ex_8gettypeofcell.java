package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex_8gettypeofcell {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
//		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//		CellType cltype = Sh.getRow(0).getCell(2).getCellType();
//		System.out.println(cltype);
		
		
	Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
	
	String value = SH.getRow(0).getCell(0).getStringCellValue();
	System.out.println(value);
	
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	               
		
		
	

}
}