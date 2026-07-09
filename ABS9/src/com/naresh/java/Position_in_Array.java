package com.naresh.java;

public class Position_in_Array {

	public static void main(String[] args) {
		String[] name= {"Selinium","Java","Ruby","Csharp"};
		
		for(int i=0;i<name.length;i++) {
			System.out.println("The position of name :"+i+" is "+ name[i]);
		}
		System.out.println("The Java word char is : " +name[1].length());

	}

}
