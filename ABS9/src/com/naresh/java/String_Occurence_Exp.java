package com.naresh.java;

public class String_Occurence_Exp {

	public static void main(String[] args) {
		//Sore the Data
		String name ="Java is a programming language";
		
		//get the length
		int full = name.length();
		System.out.println(full);
		
		//verify the specific letter how many time is there
		int verify = name.replaceAll("a", "").length();
		System.out.println(verify);
		
		//we need to substract
		int count =full-verify;
		System.out.println("a  available in this word in  "+count);
		

	}

}
