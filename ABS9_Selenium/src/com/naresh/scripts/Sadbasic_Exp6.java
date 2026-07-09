package com.naresh.scripts;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp6 {
	WebDriver driver;
	public void LaunchAUT() throws InterruptedException {
		 //Scanner Class
		Scanner sc = new Scanner(System.in);
		System.out.println("Mr User provide the no, how many time URL we want's to Execute");
		
		int url = sc.nextInt();
		
		 for(int i=1;i<=url;i++) {
			 System.setProperty("WebDriver.chrome.driverq", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			 driver = new ChromeDriver();
			 driver.get("https://www.facebook.com/");
			 Thread.sleep(2000);
			 driver.manage().window().maximize();
		 }
	}

	public static void main(String[] args) throws InterruptedException {
	 
		Sadbasic_Exp6 obj = new Sadbasic_Exp6();
		obj.LaunchAUT();

	}

}
