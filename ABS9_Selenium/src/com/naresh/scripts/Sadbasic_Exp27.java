package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp27 {
	
	WebDriver driver;
	JavascriptExecutor jse;
	
	public void LaunchAUT() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void Senddata() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		WebElement user =driver.findElement(By.id("username"));
		jse.executeScript("arguments[0].value='abcd@gamil.com'; ", user);
		Thread.sleep(2000);
		
		WebElement pass = driver.findElement(By.id("password"));
		jse.executeScript("arguments[0].value='hhdhdjhj';", pass);
		Thread.sleep(2000);
	}
	public void Click() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		WebElement login = driver.findElement(By.id("Login"));
		jse.executeScript("arguments[0].click(); ", login);
		Thread.sleep(2000);
	}
	
	public void Hilight() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		WebElement highli = driver.findElement(By.id("username"));
		jse.executeScript("arguments[0].style='border:5px solid red';", highli);
		Thread.sleep(2000);
		
		WebElement highli1 = driver.findElement(By.id("password"));
		jse.executeScript("arguments[0].style='border:5px solid red';", highli1);
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp27 obj = new Sadbasic_Exp27();
		
		obj.LaunchAUT();
		obj.Senddata();
		obj.Click();
		
		obj.Hilight();

	}

}
