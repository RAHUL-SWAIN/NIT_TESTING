package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Sadbasic_Exp9 {
	
	WebDriver driver;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(2000);
		driver.manage().window().maximize();			
		
	}
	public void Salesforcelogin2(String Uname, String Pwd) throws InterruptedException {
		driver.findElement(By.id("username")).sendKeys(Uname);
		Thread.sleep(2000);
		
		driver.findElement(By.id("password")).sendKeys(Pwd);
		Thread.sleep(2000);
		
		driver.findElement(By.id("Login")).click();
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp9 obj = new Sadbasic_Exp9();
		obj.LaunchAUT();
		
		//+ve test
		   obj.Salesforcelogin2("abcdabcd@gmail.com","abcdabcd");
		//-ve test
		   obj.Salesforcelogin2("fdfdfd@gmail.com","jshdjss");
		   obj.Salesforcelogin2("nsjhjsh","jksdhjshdsj");

	}

}
