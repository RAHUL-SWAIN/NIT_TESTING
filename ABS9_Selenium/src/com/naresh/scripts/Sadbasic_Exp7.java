package com.naresh.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp7 {
	
	WebDriver driver;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("WebDriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	
	public void getCuuentURL() {
		String expected = "https://www.facebook.com/";
		String actual = driver.getCurrentUrl();
		  System.out.println(actual);
		  if(expected.equalsIgnoreCase(actual)) {
			  System.out.println("Both are same");
		  }else {
			  System.out.println("Both are not same");
		  }
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp7 obj = new Sadbasic_Exp7();
		
		obj.LaunchAUT();
		obj.getCuuentURL();

	}

}
