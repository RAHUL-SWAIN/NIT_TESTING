package Pac_1;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Sadbasic_5 {

	@BeforeMethod
	public void LaunchAUT() {
	
		System.out.println("The Application Open");
		
	}
	@Test(priority=0)
	  public void Login() {
		  System.out.println("Login Method");
		 
	  }
	  @Test(priority=1)
	  public void SendData() {
		  System.out.println("SendData Method");
		 
	  }
	  @Test(priority=3)
	  public void Logout() {
		  System.out.println("Logout Method");
		 
	  }
	  @Test(priority=2)
	  public void GetTitle() {
		  System.out.println("Get Title Method");

	  }
	  @Test(priority=2)
	  public void Pass() {
		  System.out.println("Pass Method");
	  }

}
