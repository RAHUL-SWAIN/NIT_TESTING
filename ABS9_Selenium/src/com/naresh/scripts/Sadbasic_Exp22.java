package com.naresh.scripts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp22 {
	
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.nopcommerce.com/en/demo/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void MultiWindow() throws InterruptedException {
		
		String Parent_Window =driver.getWindowHandle();
		driver.findElement(By.xpath("//span[text()='Admin area']")).click();
		
		Set<String> allwindows = driver.getWindowHandles();
		
		for(String handles:allwindows) {
			if(!handles.equalsIgnoreCase(Parent_Window)) {
				
				driver.switchTo().window(handles);
				
				driver.findElement(By.id("Email")).clear();
				Thread.sleep(2000);
				
				driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
				Thread.sleep(2000);
				
				driver.findElement(By.id("Password")).clear();
				Thread.sleep(2000);
				
				driver.findElement(By.id("Password")).sendKeys("admin");
				Thread.sleep(2000);
				
				driver.findElement(By.xpath("//button[text()='Log in']")).click();
			}
		}		
	}
	public void CloseAUT() {
		driver.quit();
	}
	
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp22 obj = new Sadbasic_Exp22();
		
		obj.LaunchAUT();
		obj.MultiWindow();
		obj.CloseAUT();

	}

}
