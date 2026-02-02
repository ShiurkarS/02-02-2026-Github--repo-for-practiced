	package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex_9getdatabyverifyingcell {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex9 excelsheet.xlsx\\");
		
//		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//		
//		Cell S1 = Sh.getRow(0).getCell(2);
//		CellType type = S1.getCellType();
//		
//		if(type ==CellType.STRING) {
//			
//			System.out.println(S1.getStringCellValue());
//			
//			
//			
//		}
//		else if(type==CellType.NUMERIC) {
//			
//		System.out.println(S1.getNumericCellValue());
//			
//			
//			
//		}
//		else if(type==CellType.BOOLEAN) {
//			
//			System.out.println(S1.getBooleanCellValue());
//			
//			
//			
//		}
//		
		
		
		
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex9 excelsheet.xlsx\\");
	     Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
	     
	     Cell S1 = SH.getRow(0).getCell(0);
	     
	     CellType type = S1.getCellType();
	     
	     
	     
	     if(type==CellType.NUMERIC) {
	    	 
	    	 System.out.println("get numerice cell value");
	    	 
	     }
	     else if(type==CellType.STRING) {
	    	 
	    	 System.out.println("get string cell value");
	    	 
	     }
	     else if(type==CellType.BOOLEAN) {
	    	 
	    	 System.out.println("get bvoolean cell value");
	    	 
	     }
	     
	    
	    
	     
	     
	     
		
		
		
		
		
		
			
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
	          
	         
	            
	         
	            
	            
	            
	               
	               
	               
	               
	                            
	                  
	                  
	                 
	                
		
		
}
	

}