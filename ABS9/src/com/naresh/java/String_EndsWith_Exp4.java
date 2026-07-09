package com.naresh.java;

public class String_EndsWith_Exp4 {

	public static void main(String[] args) {
		String slogan = "Jana gana mana";
		
		boolean condi = slogan.endsWith("mana");
		
		if(condi) {
			System.out.println("Ends with mana");
		}else {
			System.out.println("Not ends with mana");
		}

	}

}
