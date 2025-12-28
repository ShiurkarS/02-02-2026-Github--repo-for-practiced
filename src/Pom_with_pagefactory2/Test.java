package Pom_with_pagefactory2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.log.Log;

public class Test {
	
	
	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		
		FileInputStream file=new FileInputStream("C:\\Users\\shubham shiurkar\\Documents\\Book1.xlsx");
		Sheet SH = WorkbookFactory.create(file).getSheet("Sheet1");
		
		
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		Thread.sleep(3000);
		
		Mainpage X=new Mainpage(driver);
		X.UN();
		X.PWD();
		X.LOGIN();
		
		Menupage XX=new Menupage(driver);
		XX.LOGO();
		XX.MENU();
		
		Logout XXX=new Logout(driver);
		XXX.LOGOUTBUTTON();
		
		
		
		
		
		
		
		
		
	}

}
