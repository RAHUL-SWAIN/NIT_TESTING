package com.naresh.java;

import java.util.Arrays;

public class Bobble_Sort_Exp2 {

	public static void main(String[] args) {
		int[] a = {3,6,7,8,4,2,1,9,6,5};
		System.out.println("Before Sorting the value :"+Arrays.toString(a));
		
		int n=a.length;
	//print the order sort
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n-1;j++) {
				if(a[j]>a[j+1]) {
					
					int temp=a[j];
					    a[j]=a[j+1];
					    a[j+1]=temp;
				}
				
			}
		}
		System.out.println("After sorting = " +Arrays.toString(a));
	}

}
