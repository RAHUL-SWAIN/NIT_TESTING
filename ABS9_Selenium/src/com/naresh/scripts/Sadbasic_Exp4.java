package com.naresh.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp4 {
	
	WebDriver driver;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	
	public void pageSRC() {
		
		String src = driver.getPageSource();
		  System.out.println(src);
		 if(src.contains("loginURL")) {
			 System.out.println("is available");
		 }else {
			 System.out.println("not available");
		 }
	}

	public static void main(String[] args) throws InterruptedException {
		
		Sadbasic_Exp4 obj = new Sadbasic_Exp4();
		
		obj.LaunchAUT();
		obj.pageSRC();
		

	}

}
