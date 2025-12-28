package Excel_Sheet;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex_11getalldatainacolumn{
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex_10.xlsx");
//		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
//		
//		int lastrowindex = Sh.getLastRowNum();
//		
//		for(int i=0; i<=lastrowindex; i++) {
//			
//			 Cell S1 = Sh.getRow(i).getCell(0);
//			
//			     CellType type = S1.getCellType();
//			     
//			     if(type==CellType.NUMERIC) {
//			    	 
//			    	 System.out.println(S1.getNumericCellValue());
//			    	 
//			     }
//			     else if(type==CellType.STRING) {
//			    	 
//			    	 System.out.println(S1.getStringCellValue());
//			    	 
//			     }
//			     
//			     else if(type==CellType.BOOLEAN) {
//			    	 
//			    	 System.out.println(S1.getBooleanCellValue());
//			    	 
//			     }
//		
		
		
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\ex_10.xlsx");
		Sheet SHH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		int rowno = SHH.getLastRowNum();
		
		
		for(int i=0; i<=rowno; i++) {
			
			int lastcell = SHH.getRow(i).getLastCellNum()-1;
			
			
			for(int j=0; j<=lastcell; j++) {
				
				Cell S1 = SHH.getRow(i).getCell(j);
				
				CellType type = S1.getCellType();
				
				if(type==CellType.NUMERIC) {
					
					
					System.out.println(S1.getNumericCellValue());
				}
				else if (type==CellType.STRING) {
					
					System.out.println(S1.getStringCellValue());
					
				}
				else if(type==CellType.BOOLEAN) {
					
					System.out.println(S1.getBooleanCellValue());
					
				}
				
				
				
			}
			
			
		}
		
		
			
			
			
		
		
		
		
		
		
		
		
	
		
		
		        
		
		
		
			
		  
		
		
		           
		            	
		            	
		            	
		            }
		            
		            
		            
		            
			 
			 
			 
			 
			 
			 
	}
	
		 
		    
		
		
	
		
			
			
		
	
			
		
	
