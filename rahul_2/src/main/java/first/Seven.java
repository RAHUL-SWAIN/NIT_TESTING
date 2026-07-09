package first;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Seven {
	WebDriver driver;
	JavascriptExecutor jse;
	public void LaunchAUT() {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
	}
	public void Explicity() {
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='ACs']")));
				we.click();
	}
	

	public static void main(String[] args) {
		Seven obj = new Seven();
		
		obj.LaunchAUT();
		obj.Explicity();

	}

}
