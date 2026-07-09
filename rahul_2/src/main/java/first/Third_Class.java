package first;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Third_Class {
	WebDriver driver;
	String url = "https://www.indiehackers.com/sign-in";
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	
	public void Click_Ok() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
	}
	public void Click_Cancel() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
	}
	public void Send_Data() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(4000);
		driver.switchTo().alert().sendKeys("abcd@gmail.com");
		Thread.sleep(4000);
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
	}
	public void Get_Text() throws InterruptedException {
		driver.findElement(By.linkText("Reset")).click();
		Thread.sleep(2000);
		String text = driver.switchTo().alert().getText();
		 System.out.println(text);
		driver.switchTo().alert().accept();
	}
	public static void main(String[] args) throws InterruptedException {
		Third_Class obj = new Third_Class();
		
		obj.LaunchAUT();
		obj.Click_Ok();
		obj.Click_Cancel();
		obj.Send_Data();
		obj.Get_Text();

	}

}
