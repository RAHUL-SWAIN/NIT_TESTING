package com.naresh.scripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Sadbasic_Exp11 {
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void Salesforcelogin3(String Uname,String Pwd) throws InterruptedException {
		driver.findElement(By.id("username")).sendKeys(Uname);
		Thread.sleep(2000);
		
		driver.findElement(By.id("password")).sendKeys(Pwd);
		Thread.sleep(2000);
		
		driver.findElement(By.id("Login")).click();
		Thread.sleep(3000);
	}
	
	public void Screenshort() throws IOException {
	   //take the Screensort
		 File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 
	  //Store Specific location 
		File des = new File("C:\\Users\\hp\\Pictures//selenium.jpg"); 
		
	  //merge both
		FileHandler.copy(src, des);
	}

	public static void main(String[] args) throws InterruptedException, IOException {
		Sadbasic_Exp11 obj = new Sadbasic_Exp11();
		
		obj.LaunchAUT();
		
		obj.Salesforcelogin3("abcd@g.gmail.com", "hsjjsss");
		
		obj.Screenshort();

	}

}
