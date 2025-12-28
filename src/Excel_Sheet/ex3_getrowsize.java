package Excel_Sheet;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ex3_getrowsize {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel_sheet_practice.xlsx");
//		int rowsize = WorkbookFactory.create(file).getSheet("Sheet1").getLastRowNum()+1;
//		System.out.println(rowsize);

		FileInputStream file = new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Excel_sheet_practice.xlsx");
		Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		int value = Sh.getLastRowNum()+1;
		System.out.println(value);
		
		
		
		
		
		
		

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	   
		
	  
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	  
	}

}
