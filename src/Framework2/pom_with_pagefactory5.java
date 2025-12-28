package Framework2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

public class pom_with_pagefactory5 {
		
		public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
			
			FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
			Sheet Sh = WorkbookFactory.create(file).getSheet("Sheet1");
			
			
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			Thread.sleep(4000);
			
			
			pom_with_pagefactory1 login=new pom_with_pagefactory1(driver);
			
			Sh.getRow(0).getCell(0).getStringCellValue();
			
			login.username(Sh.getRow(0).getCell(0).getStringCellValue());
			
			String password = Sh.getRow(0).getCell(1).getStringCellValue();
			
			login.password(password);
			login.click();
			
			Thread.sleep(3000);
			
			pom_with_pagefactory2 main=new pom_with_pagefactory2(driver);
			String logo1 = Sh.getRow(0).getCell(2).getStringCellValue();
			main.logo(logo1);
			
			main.menu();
			Thread.sleep(3000);
			
			pom_with_pagefactory3 logout=new pom_with_pagefactory3(driver);
			logout.logout();
			
			driver.close();
			
			
			
		}
	

}
