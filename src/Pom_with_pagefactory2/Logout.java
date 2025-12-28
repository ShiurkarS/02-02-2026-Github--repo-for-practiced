package Pom_with_pagefactory2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
	
	
	
	  @FindBy(xpath = "//a[@id='logout_sidebar_link']")  private	WebElement LOGOUT;
		
		
		Logout(WebDriver driver){
			PageFactory.initElements(driver, this);
			
		}
		
		public void LOGOUTBUTTON() {
			
			LOGOUT.click();
			
		}

	}

