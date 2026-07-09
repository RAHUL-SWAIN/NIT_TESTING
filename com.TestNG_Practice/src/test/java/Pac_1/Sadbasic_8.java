package Pac_1;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Sadbasic_8 {

	@BeforeClass
	public void LaunchAUT() {
	
		System.out.println("The Application Open");
		
	}
	@BeforeTest
	  public void Login() {
		  System.out.println("Login Method");
		 
	  }
	  @Test
	  public void SendData() {
		  System.out.println("SendData Method");
		  //This method execute first
		 
	  }
	  @Test
	  public void Logout() {
		  System.out.println("Logout Method");
		 
	  }
	  @Test
	  public void GetTitle() {
		  System.out.println("Get Title Method");

	  }
}
