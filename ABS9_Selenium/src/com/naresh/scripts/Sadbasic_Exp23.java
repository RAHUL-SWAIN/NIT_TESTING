package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sadbasic_Exp23 {
	WebDriver driver;
	Actions actobj;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	//Syntax of the Actions
		
		actobj = new Actions(driver);
		actobj.sendKeys(Keys.ESCAPE).perform();
	}
	public void Senddata() throws InterruptedException {
		WebElement we = driver.findElement(By.name("q"));
		actobj = new Actions(driver);
		
	//Type the product in search button	
		
		actobj.sendKeys(we, "i phone 16 pro").perform();
		Thread.sleep(2000);
		
		actobj.sendKeys(Keys.ENTER).perform();
		Thread.sleep(3000);
		
	//book your product
		WebElement cond = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 Pro (Natural Titanium, 256 GB)']"));
		cond.click();
		Thread.sleep(4000);
		
	//Click on Buy your product 
		driver.findElement(By.xpath("//button[@type='button']")).click();
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp23 obj = new Sadbasic_Exp23();
		
		obj.LaunchAUT();obj.Senddata();
	}

}
