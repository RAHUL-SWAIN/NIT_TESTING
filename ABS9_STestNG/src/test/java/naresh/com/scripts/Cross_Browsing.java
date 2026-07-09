package naresh.com.scripts;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class Cross_Browsing {
	WebDriver driver;
	@BeforeClass
	@Parameters("browsers")
	
 
  public void Cross(String browsers)  {
		switch(browsers.toLowerCase()) {
		case "chrome":
			System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			driver.get("https://login.salesforce.com/?locale=in");
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.manage().window().maximize();
		    break;
		    
		case "fire":
			System.setProperty("webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
			driver = new FirefoxDriver();
			driver.get("https://www.flipkart.com");
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.manage().window().maximize();
		    break;
		 
		case "Edge":
			System.setProperty("webdriver.edge.driver",  "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			driver = new EdgeDriver();
			driver.get("https://www.instagram.com");
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			driver.manage().window().maximize();
		    break;
		    
		 default:
			 driver=null;			
		}
  }
	@Test(priority=0, enabled=false)
	public void Senddata() {
		driver.findElement(By.id("username")).sendKeys("asdfgh@gmail.com");
		driver.findElement(By.id("password")).sendKeys("jkdfjdjsdj");
		driver.findElement(By.id("Login")).click();
	}
}
