package pra.com.scripts;

import org.testng.annotations.*;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Cross_Browsing {
	WebDriver driver;	
  @BeforeClass
  @Parameters("browser")
  
  public void Cross( @Optional("edge")String browser) {
	  switch(browser.toLowerCase()) {
	  	case "chrome":
		    System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		    driver = new ChromeDriver();
		    driver.get("https://login.salesforce.com/?locale=in");
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		    driver.manage().window().maximize();
		    break;
		 
	  	case "edge":
	  		System.setProperty("webdriver.edge.driver", "E:\\Selenium Drivers\\edgedriver_win64\\msedgedriver.exe");
	  		driver = new EdgeDriver();
	  		driver.get("https://www.amzone.in/");
	  		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  		driver.manage().window().maximize();
	  		break;
	  	
	  	case "fire":
	  		System.setProperty("webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
	  		driver = new FirefoxDriver();
	  		driver.get("https://flipkart.com");
	  		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  		driver.manage().window().maximize();
	  		break;
	  	default:
	  		driver = null;	  	

	  }
  }
  
  @Test(priority=0)
  public void SendData() {
	  driver.findElement(By.id("username")).sendKeys("assfdf@gmail.com");
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	  driver.findElement(By.id("password")).sendKeys("sdsjhjfhud");
	  	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	  driver.findElement(By.id("Login")).click();
  }
}
