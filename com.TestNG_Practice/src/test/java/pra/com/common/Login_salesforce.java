package pra.com.common;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import pra.com.scripts.Salesforce_login;

public class Login_salesforce extends Salesforce_login{
	static By username = By.id("username");
	static By passwprd = By.id("password");
	static By login_btn = By.id("Login");
  @Test
  public static void Login () {
	  driver.findElement(username).sendKeys("asdf@gmail.com");
	  	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  
	  driver.findElement(passwprd).sendKeys("jsjhsjdhjhs");
	  	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  
	  driver.findElement(login_btn).click();
  }
}
