package first;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Sixth {

	WebDriver driver;
	JavascriptExecutor jse;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.driver.crome", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/?locale=in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		
	}
	public void Login() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		WebElement username = driver.findElement(By.id("username"));
		jse.executeScript("arguments[0].value='asdf@gmail.com';",username);
		Thread.sleep(2000);
		
		WebElement password = driver.findElement(By.id("password"));
		jse.executeScript("arguments[0].value='asdeh343';", password);
		Thread.sleep(2000);
		
		WebElement click = driver.findElement(By.id("Login"));
		jse.executeScript("arguments[0].click()", click);
		Thread.sleep(2000);
		
	}
	public void Heiglight() throws InterruptedException, IOException {
		jse = (JavascriptExecutor)driver;
		WebElement Highlight = driver.findElement(By.id("username"));
				
		jse.executeScript("arguments[0].style='border: 6px dotted red';", Highlight);
		Thread.sleep(2000);
		
		WebElement Hilight = driver.findElement(By.id("password"));
		jse.executeScript("arguments[0].style='border: 6px solid green';", Hilight);
		Thread.sleep(2000);
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File des = new File("E:\\Videos\\Selenim.jpeg");
		FileHandler.copy(src, des);
		
		
	}
	public static void main(String[] args) throws InterruptedException, IOException {
		Sixth obj = new Sixth();
		
		obj.LaunchAUT();
		obj.Login();
		obj.Heiglight();

	}

}
