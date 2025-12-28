package Framework2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class pom_with_pagefactory7U{
	
	public static String getTD(int rowindex,int colindex) throws EncryptedDocumentException, IOException {
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
		 Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
		String value= Sh.getRow(colindex).getCell(rowindex).getStringCellValue();
		return value;
		
		 
		 
		
	}
}