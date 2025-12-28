package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex_12getalldataofexcelsheet {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		

	
//	FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex_10.xlsx");
//	Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//	
//	int lastrownumber = Sh.getLastRowNum();
//	
//	for(int i=0; i<=lastrownumber; i++) {
//		
//		int lastcellno = Sh.getRow(i).getLastCellNum()-1;
//		
//		
//		for(int j=0; j<=lastcellno; j++) {
//			
//			Cell S1 = Sh.getRow(i).getCell(j);
//			
//			CellType type = S1.getCellType();
//			
//			if(type==CellType.STRING) {
//				
//				System.out.print(S1.getStringCellValue()+" ");
//				
//				
//			}
//			else if(type==CellType.NUMERIC) {
//				
//				System.out.print(S1.getNumericCellValue()+" ");
//				
//			}
//			else if(type==CellType.BOOLEAN) {
//				
//				System.out.print(S1.getBooleanCellValue()+" ");
//				
//			}
//			
//		}
//		System.out.println();
//		
//	}
		
		
		
		
		
	FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex_10.xlsx");
	Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
	
	int rowno = SH.getLastRowNum();
	
	for(int i=0; i<=rowno; i++) {
		
		
		int colno = SH.getRow(i).getLastCellNum()-1;
		
		for(int j=0; j<=colno; j++) {
			
			Cell S1 = SH.getRow(i).getCell(j);
			
			CellType type = S1.getCellType();
			
			
			if(type==CellType.NUMERIC) {
				
				System.out.print(S1.getNumericCellValue()+" ");
				
			}
			else if(type==CellType.STRING) {
				
				System.out.print(S1.getStringCellValue()+" ");
				
			}
			else if(type==CellType.BOOLEAN) {
				
				System.out.print(S1.getBooleanCellValue()+" ");
				
			}
			
			
			
		}
		
		System.out.println();
		
		
	}
	
	
		
		
	
	
	
	
	
	
	
	
	
	
	        
	          
	          
	           
	
	
	              
	            			  
	            	  
	            	  
	            	
	            	  
	              
	               
	}     
	        
	        	  
	        	  
	          
	
	

	
	     
	    	   
	       
	
}


