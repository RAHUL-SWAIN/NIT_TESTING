package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


//Made by Sir But it's not work now bcz some feature are change

public class Sadbasic_Exp16 {
	WebDriver driver;
	String url ="https://www.salesforce.com/in/form/signup/sales-ee/?d=70130000000Enyk";
	
	public void LaunchAUT() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	public void Enterdata_page1() throws InterruptedException {
		driver.findElement(By.name("UserFirstName")).sendKeys("Rahul");
		Thread.sleep(2000);
		
		driver.findElement(By.name("UserLastName")).sendKeys("Swain");
		Thread.sleep(2000);
		
		driver.findElement(By.name("UserEmail")).sendKeys("abc@gmail.com");
				
	}
//dropdown handle 
	public void jobTitle() throws InterruptedException {
		
		WebElement job = driver.findElement(By.name("UserTitle"));
//create the object for Select
		Select slcobj = new Select(job);
		
		slcobj.selectByVisibleText("IT Manager");
		Thread.sleep(2000);
		
		slcobj.selectByIndex(3);
	}
	public void Company() throws InterruptedException {
		
		driver.findElement(By.name("CompanyName")).sendKeys("JP");
		Thread.sleep(2000);
//dropdown handle here also	
		WebElement we = driver.findElement(By.name("CompanyEmployees"));
		Select slcobj1 = new Select(we);
		slcobj1.selectByIndex(3);
		Thread.sleep(2000);
		slcobj1.selectByValue("350");
		
		driver.findElement(By.name("UserPhone")).sendKeys("849343738878");
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp16  obj = new Sadbasic_Exp16();
		
		obj.LaunchAUT();
		obj.Enterdata_page1();
		obj.jobTitle();
		obj.Company();

	}

}
