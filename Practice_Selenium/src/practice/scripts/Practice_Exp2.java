package practice.scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice_Exp2 {
	
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	
	public void SendData() throws InterruptedException {
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Shirt");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//img[@class='s-image'])[3]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000));
		
		driver.findElement(By.id("add-to-cart-button")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		
		driver.findElement(By.id("nav-cart")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		
		driver.findElement(By.xpath("//span[@class='a-icon a-icon-small-add']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='a-icon a-icon-small-add']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.name("proceedToRetailCheckout")).click();
		Thread.sleep(2000);
		
	}
	public static void main(String[] args) throws InterruptedException {
		Practice_Exp2 obj = new Practice_Exp2();
		
		obj.LaunchAUT();
		obj.SendData();

	}

}
