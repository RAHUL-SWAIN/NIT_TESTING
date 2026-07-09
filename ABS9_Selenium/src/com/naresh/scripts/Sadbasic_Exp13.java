package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sadbasic_Exp13 {
	WebDriver driver;
	String url = "https://login.salesforce.com/";
	
	public void LaunchAUT() throws InterruptedException {
		String[] browser = {"Chrome","Edge","Fire"};
		
		for(String browsers:browser) {
			
			if(browsers.equalsIgnoreCase("Chrome")) {
				System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				driver = new ChromeDriver();
				driver.get(url);
				driver.manage().window().maximize();
				
				driver.findElement(By.id("username")).sendKeys("asdsdfsdhf@gmail.com");
				Thread.sleep(2000);
				
				driver.findElement(By.id("password")).sendKeys("ddgfhdgfhg");
				Thread.sleep(2000);
				
				driver.findElement(By.id("Login")).click();
			}
			if(browsers.equalsIgnoreCase("Edge")) {
				System.setProperty("Webdriver.edge.driver", "E:\\Selenium Drivers\\edgedriver_win64\\msedgedriver.exe");
				driver = new EdgeDriver();
				driver.get(url);
				driver.manage().window().maximize();
				
				driver.findElement(By.id("username")).sendKeys("asdsdfsdhf@gmail.com");
				Thread.sleep(2000);
				
				driver.findElement(By.id("password")).sendKeys("ddgfhdgfhg");
				Thread.sleep(2000);
				
				driver.findElement(By.id("Login")).click();
				
			}
			if(browsers.equalsIgnoreCase("Fire")) {
				System.setProperty("webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
				driver = new FirefoxDriver();
				driver.get(url);
				driver.manage().window().maximize();
			}
		}
	}
	public void Senddata() throws InterruptedException {
		driver.findElement(By.id("username")).sendKeys("asdsdfsdhf@gmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.id("password")).sendKeys("ddgfhdgfhg");
		Thread.sleep(2000);
		
		driver.findElement(By.id("Login")).click();
	}
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp13 obj = new Sadbasic_Exp13();
		
		obj.LaunchAUT();
		obj.Senddata();

	}

}
