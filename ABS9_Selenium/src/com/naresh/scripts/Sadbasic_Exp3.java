package com.naresh.scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Sadbasic_Exp3 {
	
	WebDriver driver;
	
	public void LaunchAUT() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 driver = new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}
	
	public void Title() {
		String expected = "Login | Salesforce";
		String actual = driver.getTitle();
		
		System.out.println(actual);
		
		if(expected.equalsIgnoreCase(actual)) {
			System.out.println("both are same");
		}else {
			System.out.println("both are not same");
		}
	}

	public static void main(String[] args) throws InterruptedException  {
		Sadbasic_Exp3 obj =new Sadbasic_Exp3();
		obj.LaunchAUT();
		obj.Title();
		
	}

}
