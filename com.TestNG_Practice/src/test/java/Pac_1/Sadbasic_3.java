package Pac_1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Sadbasic_3 {

	@BeforeClass
	public void LaunchAUT() {
	
		System.out.println("This Before Class Method");
		
	}
	@Test
	  public void Login() {
		  System.out.println("Login Method");
		 
	  }
	  @Test
	  public void SendData() {
		  System.out.println("SendData Method");
		 
	  }
	  @AfterClass
	  public void GetTitle() {
		  System.out.println("Get Title Method");
//		  System.out.println("===============");
	  }
}
