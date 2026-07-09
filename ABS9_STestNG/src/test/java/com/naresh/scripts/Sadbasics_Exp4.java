package com.naresh.scripts;

import org.testng.annotations.*;

import org.testng.annotations.Test;

public class Sadbasics_Exp4 {
   
  @BeforeMethod
  public void LaunchAUT() {
	  System.out.println("Hello launch te application before");
  }
  @Test
  public void SendData() {
	  System.out.println("Send Data");
  }
  @Test
  public void Login() {
	  System.out.println("Login");
  }
  @AfterMethod
  public void Logout() {
	  System.out.println("Logout method");
  }
}
