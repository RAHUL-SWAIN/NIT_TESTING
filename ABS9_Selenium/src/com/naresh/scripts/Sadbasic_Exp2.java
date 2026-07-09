package com.naresh.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp2 {
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
	 //common obj
		  WebDriver driver = new ChromeDriver();
		  
	 //launch the URL
		  driver.get("https://www.youtube.com/");
	// lets wait some time
		  Thread.sleep(2000);
		  
	 //Maximize
		  driver.manage().window().maximize();
		  
		  Thread.sleep(9000);
		  
	// Close the Active Window
		  driver.close();
		  
		
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp2 obj = new Sadbasic_Exp2();
		obj.LaunchAUT();

	}

}
