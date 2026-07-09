package first;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascript_Executor {
	WebDriver driver;
	JavascriptExecutor jse;
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.driver.crome", "E:\\Selenium Drivers\\Lateat version\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		
	}
	public void Scroll_down() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(4000);
	}
	public void Scroll_up() throws InterruptedException {
		
		jse.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
		Thread.sleep(4000);
	}
	public void Refresh() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		try{ 
			jse.executeScript("history.go(0)");
			Thread.sleep(2000);
			System.out.println("Execute");
		}catch(Exception e) {
			System.err.println("it's not execute");
		}
		
	}
	public void Alert() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("alert('Hello Mr. User Welcome to Amazon worlsd')");
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
	}
	
	public void Get_Title() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		String title = jse.executeScript("return document.title").toString();
		System.out.println(title);
		Thread.sleep(2000);
	}
	public void Page_SRC() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
	    String page_SRC = 	jse.executeScript("return document.documentElement.innerText").toString();
	    System.out.println(page_SRC);
	    Thread.sleep(2000);
	}
	
	public void Go_Exp_Element() throws InterruptedException {
		jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0, 2500)");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//img[@data-a-hires='https://m.media-amazon.com/images/I/61vihvwHdBL._AC_SY400_.jpg']")).click();
	}

	public static void main(String[] args) throws InterruptedException {
		Javascript_Executor obj = new Javascript_Executor();
		
		obj.LaunchAUT();
		obj.Scroll_down();
		obj.Scroll_up();
		
		obj.Refresh();
		obj.Alert();
		obj.Get_Title();
		obj.Page_SRC();
		obj.Go_Exp_Element();
	}

}
