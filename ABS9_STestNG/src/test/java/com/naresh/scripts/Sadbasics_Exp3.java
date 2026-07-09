package com.naresh.scripts;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

public class Sadbasics_Exp3 {
 
  @BeforeMethod
  public void LaunchAUT() {
	  System.out.println("Hello launch te application");
  }
  @Test
  public void SendData() {
	  System.out.println("Send Data");
  }
  @Test
  public void Login() {
	  System.out.println("Login");
  }
  @Test
  public void Gettitle() {
	  System.out.println("Gettitle");
  }

}
