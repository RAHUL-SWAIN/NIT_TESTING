package com.naresh.scripts;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Sadbasics_Exp7 {
	@BeforeMethod
	  public void LaunchAUT() {
		  System.out.println("Hello, This the Application Launch Method");
	  }
	  @Test(priority=1)
	  public void Senddata() {
		  System.out.println("This is Senddata method");
	  }
	  @Test(priority=0)
	  public void Login() {
		  System.out.println("Login method");
	  }
	  @Test(priority=2)
	  public void Logout() {
		  System.out.println("Logout method");
	  }

}
