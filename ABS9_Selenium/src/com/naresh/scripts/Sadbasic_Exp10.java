package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp10 {
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?local=in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void Salesforcelogin() throws InterruptedException {
		
     	driver.findElement(By.id("username")).sendKeys("abc@gmail.com");
     	Thread.sleep(2000);
     	
     	driver.findElement(By.id("password")).sendKeys("asbdsdshdh");
     	Thread.sleep(2000);
     	
     	driver.findElement(By.id("Login")).click();
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp10 obj = new Sadbasic_Exp10();
		
		obj.LaunchAUT();
		obj.Salesforcelogin();

	}

}
