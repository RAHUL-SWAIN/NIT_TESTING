package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp17 {
	WebDriver driver;
	String url = "https://www.salesforce.com/in/form/signup/sales-ee/?d=70130000000Enyk";
  public void LaunchAUT() throws InterruptedException {
	  System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.get(url);
	  Thread.sleep(2000);
	  driver.manage().window().maximize();	  
  }
  public void Enterdata() throws InterruptedException {
	  driver.findElement(By.name("UserFirstName")).sendKeys("Rahul");
	  Thread.sleep(2000);
	  
	  driver.findElement(By.name("UserLastName")).sendKeys("Swain");
	  Thread.sleep(2000);
	  
	  driver.findElement(By.name("UserTitle")).sendKeys("IT Manager");
	  Thread.sleep(2000);
	  
	WebElement nextBtn = driver.findElement(By.cssSelector("a.btn-primary salesforce-sans-regular.btn-lg"));
	nextBtn.click();
//	  driver.findElement(By.linkText("Next")).click();
	  
	  
  }
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp17 obj = new Sadbasic_Exp17();
		
		obj.LaunchAUT();
		obj.Enterdata();

	}

}
