package Pom_with_pagefactory2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Menupage {
	
	     @FindBy(xpath = "//div[@class='app_logo']") private WebElement LOGO;
	     @FindBy(xpath = "(//button[@type='button'])[1]") private WebElement MENU;
	     
	
	
	Menupage(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void LOGO() {
		
		String expectedtext="Swag Labs";
		String actualtext = LOGO.getText();
		
		if(expectedtext.equals(actualtext)) {
			
			System.out.println("text get match");
			
		}
		else {
			
			System.out.println("text is not match");
		}
		
		
		
		
	}
	public void MENU() {
		
		MENU.click();
		
		
		
	}

	
	
}
