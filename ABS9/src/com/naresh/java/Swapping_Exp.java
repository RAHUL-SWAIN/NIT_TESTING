package com.naresh.java;

public class Swapping_Exp {

	public static void main(String[] args) {
		int a=40, b=30;
		  System.out.println("Before Swapping :"+a+" "+b);
		int l=a;
			//a=b;
			//b=l;
			//l=b;
			 //System.out.println("After Swapping :"+a+ " "+b);
		  a=a+b;   //a=40+30=70
		  b=a-b;   //b=70-30=40
		  a=a-b;   //a=70-30=40
		   System.out.println("After Swapping :"+a+ " "+b); 
	}

}
