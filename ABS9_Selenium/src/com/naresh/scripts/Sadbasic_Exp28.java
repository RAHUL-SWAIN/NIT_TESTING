package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sadbasic_Exp28 {
	
	WebDriver driver;
	JavascriptExecutor jse;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("Webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		driver =  new FirefoxDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void Click_on_Expected_Element() {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,1200)");
		
	//Which Element we want's
		driver.findElement(By.xpath("//img[@alt='Helmets']")).click();
	}
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp28 obj = new Sadbasic_Exp28();
		
		obj.LaunchAUT();
		obj.Click_on_Expected_Element();

	}

}
