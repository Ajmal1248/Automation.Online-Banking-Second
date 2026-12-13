package com.application.modules;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Account extends Login{
	WebDriver driver;

	public void getAccount(){
		//Basic
//		Login login = new Login();
//		login.getLogin();
//		//Basic 2 
//		new Login().getLogin();
//		//Mid Level
//		Account ac = new Account(); // calling child class on both side 
//		ac.getLogin();
		
//		Account ac1 = new Login(); // calling Parent on right side and child on left side it
		//is not possible as property is transfered from parent to child not from child to parent
//		ac1.getLogin();
		
		Login ac11 = new Account(); // calling the PARENT on left side and child on right side it is working. 
		driver = ac11.getLogin();	
		
		driver.findElement(By.xpath("//*[@id='accountButton']")).click();
		
	}
	public void accountTable() {
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
		System.out.println("Row count ="+rows.size());
	}
	
	public void getAccountMonthlyStatements() {
		//*[@id='Monthly_Statements']/li
			List<WebElement> monthlySatement = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));
			System.out.println("rows="+monthlySatement.size());
			
			for(int i=0;i<monthlySatement.size();i++)
			{
				String text = monthlySatement.get(i).getText();
				System.out.println(text);
			}
		
		}
	
	
	
}
