package com.naresh.java;

public class String_Reverse_Exp {

	public static void main(String[] args) {
		//Store the Data
		String name = "Rahul Swain";
		
		//create the one variable
		String str = "";
		
		//get the length of String 
		int count = name.length();
		
		//use for loop
		for(int i=count-1;i>=0;i--) {
			str = str+name.charAt(i);
		}
		System.out.println("The Reverse Order is =" + str);
		
		

	}

}
