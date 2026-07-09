package com.naresh.scripts;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp15 {
	
	WebDriver driver;
	public void LaunchAUT() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Mr User Provide URL");		
		String url = sc.nextLine();
		
		System.out.println("Mr user please provide expected title");
		
		String exp = sc.nextLine();
		
		System.setProperty("webdriver.Chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		
	String act = driver.getTitle();
		if(exp.equals(act)) {
			System.out.println("Both are same");
		}else {
			System.out.println("Not Same");
		}
	}

	public static void main(String[] args) {
		Sadbasic_Exp15 obj = new Sadbasic_Exp15();
		
		obj.LaunchAUT();

	}

}
