package Framework2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class pom_with_pagefactory6 {
	
	       WebDriver driver;
	       pom_with_pagefactory1 login;
	       pom_with_pagefactory2 main;
	       pom_with_pagefactory3 logout11;
	       Sheet Sh;
	       
	       
	       
	

		
		@BeforeClass
		public void openbrowser() throws InterruptedException, EncryptedDocumentException, IOException 
		{
			FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Framework.xlsx");
			 Sh = WorkbookFactory.create(file).getSheet("Sheet1");
			
			
			 driver=new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			Thread.sleep(4000);
			
			 login=new pom_with_pagefactory1(driver);
			 main=new pom_with_pagefactory2(driver);
			logout11=new pom_with_pagefactory3(driver);
			
		}
		@BeforeMethod
		public void login() throws InterruptedException
		{
			login.pom_with_pagefactory1username((Sh.getRow(0).getCell(0).getStringCellValue()));
			login.pom_with_pagefactory1password(Sh.getRow(0).getCell(1).getStringCellValue());
			login.pom_with_pagefactory1click();
			Thread.sleep(3000);
			
		}
		@Test
		public void verifylogotext()
		{
			String actualtext = main.pom_with_pagefactory2logo1();
			String expectedtext=Sh.getRow(0).getCell(2).getStringCellValue();
			Assert.assertEquals(actualtext, expectedtext,"TEXT GET MATCH");
			
			main.pom_with_pagefactory2menu();
			
		
			
		}
		@AfterMethod
		public void logout() {
			
			logout11.pom_with_pagefactory3logout();
			
		}
		@AfterClass
		public void quitbrowser()
		{
			driver.quit();
			
		}
		
		
	}


