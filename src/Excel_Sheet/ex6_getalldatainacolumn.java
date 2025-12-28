package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex6_getalldatainacolumn {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
//	Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//	
//	
//	int lastrowindex = Sh.getLastRowNum();
//		
//	
//		
//		
//		   for(int i=0; i<=lastrowindex; i++) {
//			
//		String value = Sh.getRow(i).getCell(0).getStringCellValue();
//		System.out.println(value);
//			}
		
		
		
	 
	  
	  
	   
         
            
		
	FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
	Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
	int rowno = SH.getLastRowNum();
	
	for(int i=0; i<=rowno; i++) {
		
		 String value = SH.getRow(i).getCell(0).getStringCellValue();
		 System.out.println(value);
		
		
		
	
		
	}
	
	      
	       
	       
		
		
		  
		  
		
		
		   
		   

		
		
		
		
		



	
		
		
		
		
		
		
		
		
		
		
		
        
             
                
	
		
		
		
		
		
  
		
		
		
		
		
		
		
	}

}
