package com.naresh.api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class DUMMY_API_GET {

	@Test(priority=0)
	public void Get_Method() {
		
		given()
		  .contentType("application/json")
	    
	    .when()
	      .get("https://dummy.restapiexample.com/api/v1/employees")
	    
	    .then()
	       .statusCode(200)
	       .log().all();
	    
	}
	
	@Test(priority=1)
	public void Get() {
		
		given()
		  .contentType("application/json")
		 
	   .when()
	      .get("https://dummy.restapiexample.com/api/v1/employee/3")
	      
	   .then()
	      .statusCode(200)
	      .log().all();
	}
}
