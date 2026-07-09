package Pac_1;


import org.testng.annotations.*;

public class Sadbasic_10 {
	@Test(groups="Retesting")
	public void LaunchAUT() {
	
		System.out.println("The Application Open");
		
	}
	@Test(groups= {"Regression","Smokey"})
	  public void Login() {
		  System.out.println("Login Method");
		 
	  }
	  @Test
	  public void SendData() {
		  System.out.println("SendData Method");
		 
		 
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
