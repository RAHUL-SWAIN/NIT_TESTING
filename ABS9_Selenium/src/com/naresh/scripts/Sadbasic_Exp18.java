package com.naresh.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Sadbasic_Exp18 {
	
	WebDriver driver;
	String url = "https://www.indiehackers.com/sign-in";
	
	public void LaunchAUT() throws InterruptedException {
		
		System.setProperty("webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		driver = new FirefoxDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
	}
	
	public void Click_Ok() throws InterruptedException {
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
	
	public void SendData() throws InterruptedException {
		
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		
		driver.switchTo().alert().sendKeys("abcd@gmail.com");
		Thread.sleep(2000);
		
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		
	//Invalid click_OK
		driver.switchTo().alert().accept();
		
	}
	
	public void GetText() throws InterruptedException {
		
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		
		String Text = driver.switchTo().alert().getText();
		System.out.println(Text);
		
	//to Click on last ok
		driver.switchTo().alert().accept();
	}
	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp18 obj = new Sadbasic_Exp18();
		
		obj.LaunchAUT();
		obj.Click_Ok();
		obj.Click_Cancel();
		obj.SendData();
		obj.GetText();

	}

}
