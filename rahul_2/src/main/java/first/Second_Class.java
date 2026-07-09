package first;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Second_Class {
	WebDriver driver;	
	String url = "https://www.salesforce.com/form/signup/elf-v2-login/?d=70130000000Enus";
	
	public void ASD() throws InterruptedException {
		
		  
		    System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.get(url);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.manage().window().maximize();
			
			
		}
	public void Asa() throws InterruptedException {
		driver.findElement(By.name("UserFirstName")).sendKeys("Amarit");
		Thread.sleep(2000);
		driver.findElement(By.name("UserLastName")).sendKeys("Prajash");
		Thread.sleep(2000);
		driver.findElement(By.name("UserTitle")).sendKeys("It-Manager");
		Thread.sleep(2000);
		driver.findElement(By.name("UserEmail")).sendKeys("asdf@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.name("UserPhone")).sendKeys("587993483488");
		Thread.sleep(2000);
		
	WebElement emp = driver.findElement(By.name("CompanyEmployees"));
	Select empobj = new Select(emp);
	empobj.selectByVisibleText("21 - 200 employees");
	Thread.sleep(2000);
	
	driver.findElement(By.name("CompanyName")).sendKeys("S-Curel");
	Thread.sleep(2000);
	
	WebElement Countrydropdown = driver.findElement(By.name("CompanyCountry"));
	Select Countryobj = new Select(Countrydropdown);
	Countryobj.selectByValue("IN");
	
	Thread.sleep(2000);
	
	
	
//	driver.findElement(By.id("agree_to_all-FqeY-cbxLbl")).click();
//	Thread.sleep(2000);
	driver.findElement(By.xpath("(//div[@class='checkbox-ui'])[2]")).click();
	Thread.sleep(2000);
	
//	driver.findElement(By.className("submit btn btn-lg btn-primary salesforce-sans-regular  btn-full")).click();
	
	driver.findElement(By.xpath("//button[text()='start my free trial']")).click();
	
			
		
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		Second_Class obj = new Second_Class();
		
	   obj.ASD();
	   obj.Asa();
	}

}
