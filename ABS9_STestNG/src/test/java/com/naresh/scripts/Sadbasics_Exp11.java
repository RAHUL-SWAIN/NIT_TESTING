package com.naresh.scripts;

import org.testng.annotations.Test;

public class Sadbasics_Exp11 {
	  @Test(groups="Re-Testing")
	  public void LaunchAUT() {
		  System.out.println("Hello, This the Application Launch Method");
	  }
	  @Test(groups= {"Regression","smokey"})
	  public void Senddata() {
		  System.out.println("This is Senddata method");
	  }
	  @Test
	  public void Login() {
		  System.out.println("Login method");
	  }
	  @Test(priority=2,description="Give your msg here, This is description place")
	  public void Logout() {
		  System.out.println("Logout method");
	  }
}
