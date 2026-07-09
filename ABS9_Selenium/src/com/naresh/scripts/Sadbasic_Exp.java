package com.naresh.scripts;


		
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sadbasic_Exp {
	
	// Create a method 
	public  void LaunchAUT()  {
		//Driver Path
				System.setProperty("webdriver.chrome.driver", "E:\\Selenium Drivers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
				
		//common object
		   WebDriver driver  = new ChromeDriver();
		   
		//Launch URL
		   driver.get("https://www.amazon.in/");
		//Maximize the Window
		   driver.manage().window().maximize();
		 
		  
		  
	}		
		


	public static void main(String[] args)  {
		Sadbasic_Exp obj = new Sadbasic_Exp();
		     obj.LaunchAUT();
		}
		

	}


