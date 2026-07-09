package com.naresh.scripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Sadbasic_Exp20 {
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("WebDriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.facebook.com/login");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	public void Senddata() throws InterruptedException {
		driver.findElement(By.cssSelector("#email")).sendKeys("rahulswaingmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("[name='pass']")).sendKeys("jhdjfhjdh");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
	}
	public void TakeScreenShot() throws IOException {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File des = new File("C:\\Users\\hp\\pictures//xpath_cssSelector.jpg");
		
		FileHandler.copy(src, des);
	}
	
	public static void main(String[] args) throws InterruptedException, IOException {
		Sadbasic_Exp20 obj = new Sadbasic_Exp20();
		
		obj.LaunchAUT();
		obj.Senddata();
		obj.TakeScreenShot();

	}

}
