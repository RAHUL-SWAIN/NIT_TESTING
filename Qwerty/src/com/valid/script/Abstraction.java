package com.valid.script;

import java.util.Arrays;
import java.util.HashMap;

public class Abstraction {

	
public static void main(String[] args) {
	  HashMap<String, Integer> Stu = new HashMap<String, Integer>();
	 
	  Stu.put("Rahul", 1);
	  Stu.put("Swain", 2);
	  Stu.put("Kailash", 3);
	  Stu.put("Rahul", 4);
	  
	  
	  System.out.println("The value of = " + Stu.get("Rahul"));
	  
	 for(String studs:Stu.keySet()) {
		 System.out.println(studs);
	 }
	 
	 for(Integer Value:Stu.values()) {
		 System.out.println("The Name vlaues are = " + Value);
	 }
	}
}
