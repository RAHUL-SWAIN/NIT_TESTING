package Pac_1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Sadbasic_4 {

	@BeforeTest
	public void LaunchAUT() {
	
		System.out.println("This BeforeTest Method");
		
	}
	@BeforeMethod
	  public void Login() {
		  System.out.println("Before Method");
		 
	  }
	  @Test
	  public void SendData() {
		  System.out.println("SendData Method");
		 
	  }
	  @Test
	  public void Logout() {
		  System.out.println("Logout Method");
		 
	  }
	  @AfterTest
	  public void GetTitle() {
		  System.out.println("Get Title Method");

	  }
}
