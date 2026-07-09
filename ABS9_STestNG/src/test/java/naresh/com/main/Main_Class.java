package naresh.com.main;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Main_Class {
	public static WebDriver driver;
	public String url = "https://amazon.in/";
	public String url_1 = "https://login.salesforce.com/?locale=in";
	
  @BeforeMethod
  public void LaunchAUT() {
	  System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.get(url);
	  driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	  driver.manage().window().maximize();
	  
  }
  @AfterMethod
  public void CloseAUT() {
	  driver.quit();
  }
}
