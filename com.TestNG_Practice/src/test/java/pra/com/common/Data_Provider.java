package pra.com.common;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.*;
import org.testng.annotations.DataProvider;

import pra.com.main.MainClass;

public class Data_Provider extends MainClass {
		static By uname = By.id("username");
		static By p_wd = By.id("password");
		static By login_btn = By.id("Login");
		
	@Test(dataProvider="logindata")
	public void senddata(String usernames, String passwrd) {
		driver.findElement(uname).sendKeys(usernames);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		driver.findElement(p_wd).sendKeys(passwrd);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(200));
		driver.findElement(login_btn).click();
	}
	
  @DataProvider(name="logindata")
  public Object[][] logindata() {
	  Object[][] data= new Object[2][2];
	  
	  data[0][0] = "asdf@gmail.com";
	  data[0][1] = "jkdjshdj";
	  
	  data[1][0] = "fdsafer@gmail.com";
	  data[1][1] = "jdjhdd";
	  return data;
  }
}
