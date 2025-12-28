package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex4_getcolsizeinrow {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel_sheet_practice.xlsx");
//		short cellsize = WorkbookFactory.create(file).getSheet("Sheet1").getRow(1).getLastCellNum();
//		System.out.println(cellsize);
		
		
	
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel_sheet_practice.xlsx");
		
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		
		short lastrowno = Sh.getRow(0).getLastCellNum();
		
		System.out.println(lastrowno);
		
		
		
			
		
		
		
		
		 
		
		
		
		
		
	
		
		
		
		
		
	            
	
		
		
		
		
		
		

	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
