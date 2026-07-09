package com.naresh.java;

import java.util.Scanner;

public class Scanner_Exp {

	public static void main(String[] args) {

		//Syntax of Scanner
		Scanner sc = new Scanner(System.in);
		System.out.println("Mr User Provide the Value-1");
		int a=sc.nextInt();
		
		System.out.println("Mr User Provide the value-2");
		int b=sc.nextInt();
		
		int c=a+b;
		System.out.println("The User provided  value is ="+c);

	}

}
