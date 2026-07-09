package com.naresh.java;

import java.util.Scanner;

public class How_to_find_Prime_No {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Mr User Provide the No inside console");
		int num=sc.nextInt();
			
		int count = 0;
		
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("This is a Prime no  ");
		}else {
			System.out.println("This is not a prime no");
		}

	}

}
