package com.selenium.pageobjectmodel;

import org.openqa.selenium.WebDriver;

//JAVA ENCAPSULATION 
//variable private = can not go out of the class
//method public getter() or setter()

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SeleniumPageObjectModel {
	//JAVA CONSTRUCTOR TO REMOVE DRIVER NULL (NullPointerException)
	//Constructor Name = Same as Class Name
	//It is METHOD LIKE STRUCTURE and never use VOID or STATIC
	
	public SeleniumPageObjectModel (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	// JAVA ENCAPSULATION ALL THE VARIABLES ARE SET TO PRIVATE SO IT CAN NOT GO OUT OF THE CLASS.
	// METHOD PUBLIC GETTER OR SETTER OR BOTH
	//@FindBy ==> Selenium Annotation
	@FindBy(xpath="//*[@id='username']")
	private WebElement user;
	@FindBy(xpath="//*[@id='password']")
	private WebElement password;
	@FindBy(xpath="//*[@type='submit']")
	private WebElement login;
	@FindBy(xpath="//*[@id='logoutButton']")
	private WebElement logOut;
	
	public WebElement getUser() {
		return user;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLogin() {
		return login;
	}
	public WebElement getLogOut() {
		return logOut;
	}
	
	
	
	
	

}
