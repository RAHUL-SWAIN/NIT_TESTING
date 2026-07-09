package com.naresh.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp14 {

	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		
		System.setProperty("webDriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver =  new ChromeDriver();
		driver.get("https://www.google.com");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void navigate() throws InterruptedException {
		driver.navigate().to("https://www.amazon.in/");
		Thread.sleep(2000);
		
		driver.navigate().back();
		Thread.sleep(2000);
		
		driver.navigate().forward();
		Thread.sleep(2000);
		
		driver.navigate().refresh();
	}
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp14 obj = new Sadbasic_Exp14();
		
		obj.LaunchAUT();
		obj.navigate();

	}

}
