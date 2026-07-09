package com.naresh.scripts;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Sadbasic_Exp19 {
	WebDriver driver;
	String url = "https://www.indiehackers.com/sign-in";
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("WebDriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	public void Click_OK() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
	}
	public void Click_Cancel() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
	}
	public void sendData() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		
		driver.switchTo().alert().sendKeys("abcddfdf@gmail.com");
		Thread.sleep(2000);
		
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		
		driver.switchTo().alert().accept();
	}

	public void GetText() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		
		String Text = driver.switchTo().alert().getText();
		System.out.println(Text);
		
		driver.switchTo().alert().accept();
	}
	public void SignUp() throws InterruptedException {
		driver.findElement(By.id("ember48")).sendKeys("abcd@gmail.com");
		Thread.sleep(2000);
		
		driver.findElement(By.id("ember49")).sendKeys("rydrdrd");
		Thread.sleep(2000);
		
		driver.findElement(By.id("ember50")).click();
	}
	
	public void TakeScreenShot() throws IOException {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File des = new File("C:\\Users\\hp\\Pictures//selenium.jpg");
		
		FileHandler.copy(src, des);
	}
	public static void main(String[] args) throws InterruptedException, IOException {
		Sadbasic_Exp19 obj = new Sadbasic_Exp19();
		
		obj.LaunchAUT();
		obj.Click_OK();
		obj.Click_Cancel();
		obj.sendData();
		obj.GetText();
		obj.SignUp();
		obj.TakeScreenShot();

	}

}
