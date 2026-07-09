package com.naresh.java;

import java.util.Scanner;

public class Range_Prime_No {

	public static void main(String[] args) {
		int min,max,i,j;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Mr User Provide the Minmum Prime no");
		min=sc.nextInt();
		
		System.out.println("Mr User Provide the Maximum Prime no");
		max=sc.nextInt();
		
		for(i=min;i<=max;i++) {
			for(j=2; j < i ; j++) {
				if(i%j==0) {
					break;
				}
			}
			if(i==j) {
				System.out.println(i+" ");
			}
		}

	}

}
