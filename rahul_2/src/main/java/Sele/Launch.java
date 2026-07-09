package Sele;


import java.io.*;
import java.util.*;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Launch  {
 
	WebDriver driver;
	String url = "https://www.nopcommerce.com/en/demo";
	public void LaunchAUT() throws InterruptedException {
		driver = new ChromeDriver();
		driver.get(url);
		Thread.sleep(2000);		
		driver.manage().window().maximize();		
		}
	
	public void frame() {
		int[] a = {1,2};
		int[] b = {1,2};
		boolean sta = Arrays.equals(a, b);
		
		if(sta==true) {
			System.out.println("Same");
		}else {
			System.out.println("not same");
		}		 
		
		
	}
	public void AS() {
		System.out.println("Hi this As method");
	}
	
	public static void main(String[] args) throws InterruptedException, IOException  {
		Launch obj = new Launch();
		
     //obj.LaunchAUT();
     //obj.frame();
     obj.AS();
	

     
	}

}
