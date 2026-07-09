package com.naresh.scripts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Sadbasics_Exp5 {
	@BeforeClass
	  public void LaunchAUT() {
		  System.out.println("Hello launch te application before");
	  }
	  @Test
	  public void SendData() {
		  System.out.println("Send Data method");
	  }
	  @Test
	  public void Login() {
		  System.out.println("Login method");
	  }
	  @AfterClass
	  public void Logout() {
		  System.out.println("Logout method");
	  }
}
