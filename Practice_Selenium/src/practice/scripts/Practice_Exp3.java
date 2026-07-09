package practice.scripts;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

public class Practice_Exp3 {
	WebDriver driver;
	public void Adc() {
		System.setProperty("webdriver.gecko.driver", "E:\\Browser\\geckodriver-v0.36.0-win64\\geckodriver.exe");
		driver = new FirefoxDriver();
		driver.get("https://www.instagram.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
	}
	public void Screenshot() throws IOException {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		File des = new File("C:\\Users\\hp\\Pictures//Sel_1");
		
		FileHandler.copy(src, des);
	}
	public static void main(String[] args) throws IOException {				
		Practice_Exp3 obj = new Practice_Exp3();
		
		obj.Adc();
		obj.Screenshot();
		
	}
	

}
