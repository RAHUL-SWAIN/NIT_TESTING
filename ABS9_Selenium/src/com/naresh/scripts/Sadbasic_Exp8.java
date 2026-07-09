package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp8 {
	WebDriver driver;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("WebDriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	
	public void Senddata() throws InterruptedException {
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("i phone 16 pro");
		Thread.sleep(2000);
		driver.findElement(By.id("nav-search-submit-button")).click();
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp8 obj = new Sadbasic_Exp8();
		
		obj.LaunchAUT();
		obj.Senddata();

	}

}
