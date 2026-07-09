package com.naresh.java;

import java.util.HashMap;

public class HarshMap_Exp {

	public static void main(String[] args) {
		//Syntax of HarshMap
		HashMap<String, Integer> emp = new HashMap<String, Integer>();
		//Store the Data
		emp.put("JAVA", 21);
		emp.put("Selinium", 22);
		emp.put("Python", 23);
		emp.put("Pychan", 24);
		emp.put("Ruby", 25);
		emp.put("Cucumber", 26);
		
		//get the Data
		
		System.out.println("The value of "+emp.get("Ruby"));
		System.out.println("The value of "+emp.get("Cucumber"));
		
		//get the only keys 
		
		for(String emps:emp.keySet()) {
			System.out.println(emps);
		}
		
		//get the only vlaues 
		
		for(Integer id:emp.values()) {
			System.out.println("The HashMap Store value is : "+ id);
		}
		  
		
		

	}

}
