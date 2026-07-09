package com.naresh.java;

public class Even_no_Exp {

	public static void main(String[] args) {
		int[] a= {1,2,4,3,5,6,7,8,9};
		//for Each loop
		for(int c:a) {
			if(c%2==0) {
				System.out.println("This is Even No = "+c);
			}
		}
		for(int c:a){
			if(c!=0) {
				System.out.println("It's Odd no = " + c);
			}
		}

	}

}
