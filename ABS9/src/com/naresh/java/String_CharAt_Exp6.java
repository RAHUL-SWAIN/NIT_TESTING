package com.naresh.java;

public class String_CharAt_Exp6 {

	public static void main(String[] args) {
		String name = "Selinium with java";
		     char first  =name.charAt(1);
		     System.out.println("The first letter is = "+first);
		     
		     char second = name.charAt(12);
		     System.out.println("12 th no position available this letter = "+second);

		     //print all char
		      for(int i=0; i<name.length();i++) {
		    	  char count = name.charAt(i);
		    	  System.out.print(count);
		      }
		     
	}

}
