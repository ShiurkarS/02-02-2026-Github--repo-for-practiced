package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.crypt.temp.AesZipFileZipEntrySource;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex5_getalldatainrow {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
//		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//		int lastcellindex = Sh.getRow(0).getLastCellNum()-1;  //4-1=3
//		
//		for(int i=0; i<=lastcellindex; i++) 
//		{
//			String value = Sh.getRow(0).getCell(i).getStringCellValue();
//			System.out.print(value+" ");
//			
//		}
		
//		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//		
//		int lastcellnum = Sh.getRow(0).getLastCellNum()-1;
//		
//		for(int i=0; i<=lastcellnum; i++) {
//			
//			String value = Sh.getRow(0).getCell(i).getStringCellValue();
//			System.out.println(value);
//			
//		}
		     
		
		
	
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel-Sheet_practice2.xlsx");
		Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
	   
		
		int rowno = SH.getRow(1).getLastCellNum()-1;
		
		for(int i=0; i<=rowno; i++) {
			
			String value = SH.getRow(1).getCell(i).getStringCellValue();
			
		     System.out.println(value);
			
			
		}
		
	      
	     
		
		
		
		
		
	
	
	
	
	
	
	
	
	 
	 
	 
	 
	 
	 
	  
	  
	  
	   
	   
	   
		
		
	
		
		
		
		
		
	
		
	

	

}
	}
