package com.naresh.java;

public class First_Letter_UpperCase {

	public static void main(String[] args) {
		//Store the Data
		String name = "rahul";
		
		//print first UpperCase
		String first = name.substring(0,1);
		
		//remaining letter
		String remain = name.substring(1,name.length());
		
		//print to UpperCase
		String k = first.toUpperCase();
		
		//print Full name
		
		String f_name = k+remain;
		System.out.println(" Full name is = "+f_name);

	}

}
