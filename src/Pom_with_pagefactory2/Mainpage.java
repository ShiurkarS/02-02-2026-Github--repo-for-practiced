package Pom_with_pagefactory2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Mainpage {
	
@FindBy(xpath = "(//input[@class='input_error form_input'])[1]")	private WebElement USERNAME;
@FindBy(xpath = "(//input[@class='input_error form_input'])[2]")	private WebElement PASSWORD;
@FindBy(xpath = "//input[@type='submit']")	private WebElement LOGIN;
	
	
	Mainpage(WebDriver driver){
		
		PageFactory.initElements(driver, this);
		
	}
	
	public void UN() {
		
		USERNAME.sendKeys("standard_user");
		
	}
	public void PWD() {
		
		PASSWORD.sendKeys("secret_sauce");
		
		
	}
	public void LOGIN() {
		
		LOGIN.click();
		
		
	}

}
