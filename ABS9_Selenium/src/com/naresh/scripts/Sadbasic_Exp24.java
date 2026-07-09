package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp24 {
	
	WebDriver driver;
	JavascriptExecutor jse;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void Senddata() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		jse.executeScript("arguments[0].value='i phone 15 ';", search);
		Thread.sleep(2000);
	}
	
	 public void Click() throws InterruptedException {
		 jse = (JavascriptExecutor)driver;
		 WebElement click = driver.findElement(By.id("nav-search-submit-button"));
		 Thread.sleep(2000);
		 jse.executeScript("arguments[0].click();", click);
	 }
		
		
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp24 obj = new Sadbasic_Exp24();
		
		obj.LaunchAUT();
		obj.Senddata();
		obj.Click();
	}

}
