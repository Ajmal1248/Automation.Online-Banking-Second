package com.application.modules;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Login {
	WebDriver driver;
	public  WebDriver getLogin()  {
		WebDriver driver = DriverManager.getBrowwer("Edge");
		
	//	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//1:34
	
		driver.get(BaseConfig.getConfig("URL"));
		
		//SeleniumPageObjectModel pom = new SeleniumPageObjectModel (); WE CAN USE pom or new SeleniumPageObjectModel () both are equal as int a = 10 so a=10.
		new SeleniumPageObjectModel (driver).getUser().sendKeys(BaseConfig.getConfig("USER_NAME"));
		new SeleniumPageObjectModel (driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD"));
		new SeleniumPageObjectModel (driver).getLogin().click();
		
		boolean logOutBtnIsDisplayed = new SeleniumPageObjectModel (driver).getLogOut().isDisplayed();
		
		
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(logOutBtnIsDisplayed, logOutBtnIsDisplayed);
		sa.assertAll();
		//driver.quit();
		return driver;
			
		
	}}	
		
	
