package practice.scripts;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

public class Practice_Exp1 {
	WebDriver driver;
	 public void LaunchAUT() throws InterruptedException {
		 System.setProperty("WebDriver.gecko.driver", "E:\\Selenium Drivers\\geckodriver-v0.36.0-win-aarch64\\geckodriver.exe");
		 driver= new FirefoxDriver();
		 driver.get("https://login.salesforce.com/");
		 Thread.sleep(2000);
		 driver.manage().window().maximize();
		 
		 
	 }
	 public void Senddata() throws InterruptedException {
		 driver.findElement(By.id("username")).sendKeys("assds@gmil.com");
		 Thread.sleep(2000);
		 
		 driver.findElement(By.id("password")).sendKeys("kljjasdjj");
		 Thread.sleep(2000);
		 
		 driver.findElement(By.id("Login")).click();
		 Thread.sleep(4000);
	 }
	 public void TakeScreenshot() throws IOException {
		 File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		 
		 File des = new File("C:\\Users\\hp\\Pictures//selenium.jpg");
		 
		 FileHandler.copy(src, des);
	 }
	 
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		Practice_Exp1 obj = new Practice_Exp1();
		obj.LaunchAUT();
		obj.Senddata();
		obj.TakeScreenshot();

	}

}
