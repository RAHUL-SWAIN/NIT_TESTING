package Pac_1;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Sadbasic_9 {
	@BeforeClass
	public void LaunchAUT() {
	
		System.out.println("The Application Open");
		
	}
	@Test(priority=0, enabled=false)
	  public void Login() {
		//skip any expected Testcase
		  System.out.println("Login Method");
		 
	  }
	  @Test(priority=1)
	  public void SendData() {
		  System.out.println("SendData Method");
		 
	  }
	  @Test(priority=3, enabled=false)
	  public void Logout() {
		  System.out.println("Logout Method");
		 
	  }
	  @Test(priority=2,description="This is Get title description")
	  public void GetTitle() {
		  //Here add any Description it's showing on the after testcase execute  
		  System.out.println("Get Title Method");

	  }
}
