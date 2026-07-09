package Pac_1;

import org.testng.annotations.*;


public class Sadbasic_2 {
	@BeforeMethod
	public void LaunchAUT() {
	
		System.out.println("This Before Method");
		
	}
	@Test
	  public void Login() {
		  System.out.println("Login Method");
		 
	  }
	  @Test
	  public void SendData() {
		  System.out.println("SendData Method");
		 
	  }
	  @AfterMethod
	  public void GetTitle() {
		  System.out.println("LogOut Method");
		  System.out.println("===============");
	  }
}
