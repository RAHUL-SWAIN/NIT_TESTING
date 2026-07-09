package com.naresh.java;

public class Array_Exp2 {
	public void Array_2nd_Dimensional() {
		//syntax of Array
		int[][] b = new int[2][2];
		//Store the value
		b[0][0]=13;
		b[0][1]=15;
		b[1][0]=18;
		b[1][1]=20;
		System.out.println("The 2nd Dimensional Array 2nd Array Position is " +b[0][1]);
		
	}

	public static void main(String[] args) {
		Array_Exp2 obj = new Array_Exp2();
		obj.Array_2nd_Dimensional();

	}

}
