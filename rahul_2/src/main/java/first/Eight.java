package first;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Eight {
	WebDriver driver;
	public void LaunchAUT() {
		driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		
	}

	public static void main(String[] args) {
		Eight obj = new Eight();
		obj.LaunchAUT();

	}

}
