package com.naresh.java;

public class String_equals_IgnoreCase {

	public static void main(String[] args) {
		String name1 = "RahUL";
		String name2 = "RaHul";
		
		if(name1.equalsIgnoreCase(name2)) {
			System.out.println("Both are Same");
		}else {
			System.out.println("Both are not same");
		}

	}

}
