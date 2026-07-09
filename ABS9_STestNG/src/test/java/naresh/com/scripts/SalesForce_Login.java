package naresh.com.scripts;

import org.testng.annotations.Test;

import naresh.com.common.Sales_Force_Login;
import naresh.com.main.Main_Class;

public class SalesForce_Login extends Main_Class {
    @Test
	public void Sales_Login() {
    	Sales_Force_Login.login_salesforce();
	}
}
