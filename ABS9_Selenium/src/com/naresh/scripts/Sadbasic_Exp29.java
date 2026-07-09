package com.naresh.scripts;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sadbasic_Exp29 {
	WebDriver driver;
	
	public void LaunchAUT() {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
	}
	public void Explicitly() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='ACs']")));
		we.click();
	}
	public static void main(String[] args) {
		Sadbasic_Exp29 obj = new Sadbasic_Exp29();
		
		obj.LaunchAUT();
		obj.Explicitly();

	}

}
