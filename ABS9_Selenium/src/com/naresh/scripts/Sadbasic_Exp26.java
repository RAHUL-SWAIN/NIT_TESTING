package com.naresh.scripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp26 {
	WebDriver driver;
	JavascriptExecutor jse;
	
	public void launchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	
	public void getTitle() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		String title = jse.executeScript("return document.title").toString();
		System.out.println(title);
		Thread.sleep(2000);
		
	}
	
	public void getPageSRC() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		String src = jse.executeScript("return document.documentElement.innerText; ").toString();
		System.out.println(src);
		Thread.sleep(2000);
	}
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp26 obj = new Sadbasic_Exp26();
		
		obj.launchAUT();
		obj.getTitle(); 
		obj.getPageSRC();

	}

}
