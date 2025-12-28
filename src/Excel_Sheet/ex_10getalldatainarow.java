package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;

public class ex_10getalldatainarow{
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex_10.xlsx");
	      
//		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//		   int lastcellindex = Sh.getRow(0).getLastCellNum()-1;
//		
//		for(int i=0;  i<=lastcellindex; i++) {
//			
//			Cell S1 = Sh.getRow(0).getCell(i);
//			
//			CellType type = S1.getCellType();
//			
//			
//			if(type==CellType.NUMERIC) {
//				
//				System.out.print(S1.getNumericCellValue()+" ");
//				
//			}
//			else if(type==CellType.STRING) {
//				
//			System.out.print(S1.getStringCellValue()+" ");
//				
//			}
//			else if(type==CellType.BOOLEAN) {
//				
//				System.out.print(S1.getBooleanCellValue()+" ");
//				
//			}
		
		
		
		
		
		FileInputStream file =new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex_10.xlsx");
		Sheet SHH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		int lastcellno = SHH.getRow(0).getLastCellNum()-1;
		
		for(int i=0; i<=lastcellno; i++) {
			
			Cell S1 = SHH.getRow(0).getCell(i);
			CellType type = S1.getCellType();
			
			if(type==CellType.NUMERIC) {
				
				
				System.out.println(S1.getNumericCellValue());
			}
			else if(type==CellType.STRING) {
				
				System.out.println(S1.getStringCellValue());
				
			}
			else if(type==CellType.BOOLEAN) {
				
				
				System.out.println(S1.getBooleanCellValue());
				
			}
			
			
			
		}
		
		

		
		
		
		
		
			
			
			
		
		
		
		
			
			
			
			
		
		
		
		
		
		
			
		
		
	}}