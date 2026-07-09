package com.naresh.scripts;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp5 {
	
	WebDriver driver;
	
	public void LaunchAUT() throws InterruptedException {
	 //Scanner Class
		Scanner sc = new Scanner(System.in);
		System.out.println("Mr User pls provide expected url , Here");
		
		String url = sc.nextLine();
		
		System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);
		driver.manage().window().maximize();
	}

	public static void main(String[] args) throws InterruptedException {
		Sadbasic_Exp5 obj = new Sadbasic_Exp5();
		obj.LaunchAUT();

		
		
	}

}
