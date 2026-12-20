package com.manage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
	static WebDriver driver;
	//When method is static global variable is static
	public static WebDriver getBrowwer(String browserName) {
		 
		if(browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		
		if(browserName.contains("Safari")) {
			driver = new SafariDriver();
		}
		if(browserName.contains("IE")) {
			driver = new InternetExplorerDriver();
		}
		//We can use contains and equalsIgnoreCase both ==> equalIsIgnoreCase is better because it removes Upper lower case sensitivity. 
		if(browserName.equalsIgnoreCase("Edge")) {
		 driver = new EdgeDriver();
		}
		return driver;
	}
}
