package first;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.Collections;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.JavascriptExecutor;




public class Fourth {
	WebDriver driver;
	Actions actobj;
	JavascriptExecutor jse;
	
	public void Launch() throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		}
	public void SendData() throws InterruptedException {
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		Thread.sleep(2000);
		jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].value='i phone latest';", search);
		Thread.sleep(2000);
	}
	public void iphone() throws InterruptedException {
		WebElement src_btn = driver.findElement(By.id("nav-search-submit-button"));
		Thread.sleep(2000);
		jse  = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].click();", src_btn);
		Thread.sleep(2000);
		
		WebElement Ele_1 = driver.findElement(By.xpath("(//span[text()='iPhone 16 256 GB: 5G Mobile Phone with Camera Control, A18 Chip and a Big Boost in Battery Life. Works with AirPods; Black'])[1]"));
		Thread.sleep(2000);
		jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].click();", Ele_1);
		
		
		 
		 }
			
	
	
	
	
	public static void main(String[] args) throws IOException, InterruptedException {
		Fourth fb = new Fourth();
				
		fb.Launch();
		fb.SendData();
		fb.iphone();
		
	}

}
