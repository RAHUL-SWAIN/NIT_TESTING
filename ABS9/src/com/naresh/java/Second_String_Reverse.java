package com.naresh.java;

import java.util.Scanner;

public class Second_String_Reverse {

	public static void main(String[] args) {
		
	//Syntax of Scanner Class
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter first, Second, third name ");
	//Scan the name from console
		String name = sc.nextLine();
	//we need to Split the Name
		String[] names = name.split("\\s");
	//We will Create the Position
		String first = names[0];
		String second = names[1];
		String third = names[2];
		
	//do the String reverse as per our Expected
		String expected = new StringBuilder(second).reverse().toString();
		String expected2 = new StringBuilder(third).reverse().toString();

	//Print expected String reverse
		System.out.println("The first name is = "+first);
		System.out.println("The second name is = "+ expected);
		System.out.println("The Third name is = "+ expected2);
		

	}

}
