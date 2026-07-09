package com.naresh.java;

public class Max_Min_Number {

	public static void main(String[] args) {
	
		int[] num = {13,12,67,454,787,67};
		
		int min = num[0];
		for(int i=0;i<num.length;i++) {
			if(num[i]<min) {
				min = num[i];
			}
		}
		System.out.println("The maximum value is = "+ min);
	}

	
	
	
}
