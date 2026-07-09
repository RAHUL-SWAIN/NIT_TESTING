package com.naresh.scripts;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp25 {
	
	WebDriver driver;
	JavascriptExecutor jse;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(4000);
		
	}
	public void Scroll_Down() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(3000);
		
	}
	
	public void Scroll_Up() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
		Thread.sleep(2000);
	}

	public void Reresh() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("history.go(0)");
		Thread.sleep(2000);
	}
	public void Alert() {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("alert('Mr User Welcome to the Amazon')");
	}
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp25 obj = new Sadbasic_Exp25();
		
		obj.LaunchAUT();
		obj.Scroll_Down();
		obj.Scroll_Up();
		obj.Reresh();
		obj.Alert();
		
		

	}

}
