package naresh.com.common;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import naresh.com.scripts.SalesForce_Login;

public class Sales_Force_Login extends SalesForce_Login {
	static By uname = By.id("username");
	static By psw = By.id("password");
    static By login = By.id("Login");
	@Test
	public static void login_salesforce() {
		driver.findElement(uname).sendKeys("abcd@gmail.com");
		driver.findElement(psw).sendKeys("djlhddjdkj");
		driver.findElement(login).click();
	}
}
