package com.naresh.api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class GET_Method {
	/*
	 * Given - we need to Provide
	 * Header, Content-type, Cookies, OAuth 1.0, OAuth 2.0, Parameter
	 
	 * When - What we need provide    
	 * Request - GET, POST, PUT, PATCH, DELETE
	 
	 * Then - Under "Then" We need to provide 
	 * Validation - Response Code, Response Body,  Response Time , Header -> Content-type   - application/json 
	 */
	
	
    @Test(priority=0)
	public void Get() {
		given()
		.header("Content-type", "application/json")
		
		.when()
		.get("https://reqres.in/api/users?page=2")
		
		.then()
		.statusCode(200)
		.body("page", equalTo(2))
		.log().all();
	}
    
    @Test(priority=1)
    public void POST_Method() {
    	
    	//Store the date
    	HashMap data = new HashMap();
    	
    	data.put("name", "Rahul");
    	data.put("job", "Tester");
    	
    	given()
    	 .contentType("application/json")

    	 
       .when()
         .post("https://jsonplaceholder.typicode.com/posts")
         
       .then()
          .statusCode(201)
          .log().all();
    	 
    }
    
    @Test(priority=2)
    public void Put_Method() {
    	
    	//Store the data
    	HashMap data = new HashMap();
    	
    	data.put("name", "Kailash");
    	data.put("job", "QA");
    
    	
    	given()
    	.contentType("application/json")
        
    	.when()
    	  .put("https://jsonplaceholder.typicode.com/posts/100")
    	  
       .then()
         .statusCode(200)
         .log().all();
    }
    
    	
    @Test(priority=3)
    public void Delete_Method() {
    	
    	given()
    	 .contentType("application/json")
    	 
    	.when()
    	  .delete("https://jsonplaceholder.typicode.com/posts/101")
    	  
        .then()
           .statusCode(200);
    }
    
}
