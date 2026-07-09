package com.naresh.java;

public class Array_Exp {
	public void Array_method() {
		//Syntax of array
		int[] a = new int[6];
		//store the values
		a[0]=16;
		a[1]=17;
		a[2]=18;
		a[3]=19;
		a[4]=20;
		a[5]=21;
		
		System.out.println("The second position of the Array "+a[1]);
		
		
	}

	public static void main(String[] args) {
		Array_Exp obj = new Array_Exp();
		obj.Array_method();

	}

}
