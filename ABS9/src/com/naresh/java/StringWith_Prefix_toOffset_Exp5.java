package com.naresh.java;

public class StringWith_Prefix_toOffset_Exp5 {

	public static void main(String[] args) {
		
		String name = "Selenium with java ";
		
		boolean condition =name.startsWith("u", 6);
		
		if(condition) {
			System.out.println("Expected is true");
		}else {
			System.out.println("Expected is false");
		}

	}

}
