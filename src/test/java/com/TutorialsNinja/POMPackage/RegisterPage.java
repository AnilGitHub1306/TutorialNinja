package com.TutorialsNinja.POMPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	private WebDriver driver=null;
	
	
	public RegisterPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@name='firstname']")private WebElement firstName ;
	
	public void enterFirstName() {
		
		firstName.clear();
		firstName.sendKeys("anil");
		
	}
	
	
	
	

}
