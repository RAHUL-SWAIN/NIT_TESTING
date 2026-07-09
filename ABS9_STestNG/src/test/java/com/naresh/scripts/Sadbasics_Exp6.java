package com.naresh.scripts;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Sadbasics_Exp6 {
	@BeforeTest
	  public void LaunchAUT() {
		  System.out.println("Hello, This the BeforeTest Method");
	  }
	  @BeforeMethod
	  public void Beforemethod() {
		  System.out.println("This is Before method");
	  }
	  @Test
	  public void Login() {
		  System.out.println("Login method");
	  }
	  @Test
	  public void Logout() {
		  System.out.println("Logout method");
	  }

}
