package pra.com.main;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class MainClass {
	public static WebDriver  driver;
	public String Url = "https://www.amazon.in/";
	public String Url_2 = "https://login.salesforce.com/?locale=in";
	
	@BeforeMethod
	public void LaunchAUT() {
		System.setProperty("webdriver.chrome.dreiver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(Url_2);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
		}
	@AfterMethod
	public void CloseAUT() {
		driver.close();
	}
}
