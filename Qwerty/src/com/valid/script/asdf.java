package com.valid.script;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.io.BufferedReader;
import java.io.File;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class asdf {
	   WebDriver driver;
	  
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.instagram.com");		
		Thread.sleep(4000);
		
		driver.manage().window().maximize();
//		Thread.sleep(8000);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4000));
		
//		driver.close();
	}
	
	public void Send_data() throws InterruptedException, IOException {
		driver.findElement(By.name("username")).sendKeys("7608889257");
		Thread.sleep(2000);
		driver.findElement(By.name("password")).sendKeys("Rahul@9257");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class=' _aswp _aswq _aswv _asw_ _asx2']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class=' _aswp _aswr _aswu _asw_ _asx2']")).click();
		Thread.sleep(4000);
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File des = new File("C:\\Users\\hp\\Desktop\\MY FOLDER\\Selenium_Screenshot.jpg");
		
		FileHandler.copy(src, des);
	}
	
	
	public static void main(String[] args) throws InterruptedException, IOException{
		asdf obj = new asdf();
		
		obj.LaunchAUT();
		obj.Send_data();
		
		


	}
}


