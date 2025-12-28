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

import Pom_With_Pagefactory_DDF4.utilityclass;

public class pom_with_pagefactory7 extends pom_with_pagefactory7B {

		
	   
	       pom_with_pagefactory1 login;
	       pom_with_pagefactory2 main;
	       pom_with_pagefactory3 logout11;
	   
	       
	       
	

		
		@BeforeClass
		public void openbrowser() throws InterruptedException, EncryptedDocumentException, IOException 
		{
		
			
			
			initializebrowser();
			
			 login=new pom_with_pagefactory1(driver);
			 main=new pom_with_pagefactory2(driver);
			logout11=new pom_with_pagefactory3(driver);
			
		}
		@BeforeMethod
		public void login() throws InterruptedException, EncryptedDocumentException, IOException
		{
			login.pom_with_pagefactory1username(utilityclass.getTD(0, 0));
			login.pom_with_pagefactory1password(utilityclass.getTD(0, 1));
			login.pom_with_pagefactory1click();
			Thread.sleep(3000);
			
		}
		@Test
		public void verifylogotext() throws EncryptedDocumentException, IOException
		{
			String actualtext = main.pom_with_pagefactory2logo1();
			String expectedtext=utilityclass.getTD(0, 2);
			Assert.assertEquals(actualtext, expectedtext,"Both text are diff");
			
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
