package com.naresh.java;

import java.util.Scanner;

public class Plindram_in_java {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Mr USer Provide the Number :- ");
		int num = sc.nextInt();
		int condi = num;
		int rev =0;
		while(num!=0) {
			rev = rev*10+num%10;
			num = num/10;
		}
		//System.out.println(rev);
		if(condi==rev) {
			System.out.println("Tjis is Palindram");
		}else {
			System.out.println("THis is not Palindram");
		}

	}

}
