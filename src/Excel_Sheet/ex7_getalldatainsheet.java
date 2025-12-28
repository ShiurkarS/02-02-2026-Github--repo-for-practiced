package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex7_getalldatainsheet {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
//		Sheet Sh = WorkbookFactosry.create(file).getSheet("Sheet1");
//		int lastrowindex = Sh.getLastRowNum();
//		
//		for(int i=0;i<=lastrowindex; i++) 
//		{
//			int lastcellindex = Sh.getRow(i).getLastCellNum()-1;
//			
//			
//			for(int j=0; j<=lastcellindex; j++) {
//				
//				String value = Sh.getRow(i).getCell(j).getStringCellValue();
//				System.out.print(value+" ");
//				
//			}
//			System.out.println();
//			
//			
//		}
		
		
		  
		
	
	
	
	
	
		
		
	FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
	Sheet SHH = WorkbookFactory.create(file).getSheet("Sheet1");
	
	int lastrowno = SHH.getLastRowNum();
	
	for(int i=0; i<=lastrowno; i++) {
		
		
		int colsize = SHH.getRow(i).getLastCellNum()-1;
		
		for(int j=0; j<=colsize; j++) {
			
			String value = SHH.getRow(i).getCell(j).getStringCellValue();
			
			System.out.print(value+" ");
			
			
		}
		
		System.out.println();
		
		
		
	}
	
	
	
			
		
		
		
		
		
		
		
		
         
          
		
		
	

		
		
		
		
		
           
                 
	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
		
	}

}
