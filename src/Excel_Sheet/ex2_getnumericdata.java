package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex2_getnumericdata {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel_sheet_practice.xlsx");
//		 double value = WorkbookFactory.create(file).getSheet("Sheet1").getRow(1).getCell(0).getNumericCellValue();
//		 System.out.println(value);
		
//		Workbook Sh = WorkbookFactory.create(file);
//		Sheet Sheets = Sh.getSheet("Sheet1");
//		Row rw = Sheets.getRow(1);
//		Cell cl = rw.getCell(0);
//		double value = cl.getNumericCellValue();
//		System.out.println(value);
		
//		 double value = WorkbookFactory.create(file).getSheet("Sheet1").getRow(1).getCell(0).getNumericCellValue();
//		
//		System.out.println(value);
		
		
		
	 
		
		FileInputStream file =new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel_sheet_practice.xlsx");
		
		Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		double value = SH.getRow(1).getCell(0).getNumericCellValue();
		
		System.out.println(value);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	

		
		
		
		
		
		
		
	}

}
