package com.naresh.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sadbasic_Exp12 {
	
	WebDriver driver;
	
	String brow1 = "Chrome";
	String brow2 = "Fire";
	String url = "https://login.salesforce.com/";
	
	public void LaunchAUT() throws InterruptedException {
		
		if(brow1.equals("Chrome")) {
			System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.get(url);
			Thread.sleep(2000);
			driver.manage().window().maximize();
		}
		if(brow2.equals("Fire")) {
			System.setProperty("webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
			driver = new FirefoxDriver();
			driver.get(url);
			driver.manage().window().maximize();
			
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp12 obj = new Sadbasic_Exp12();
		obj.LaunchAUT();

	}

}
