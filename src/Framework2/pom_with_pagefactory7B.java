package Framework2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class pom_with_pagefactory7B {
	
	 WebDriver driver;
	
	public void initializebrowser() throws InterruptedException {
		 driver=new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			Thread.sleep(4000);
	}
	
	

}
