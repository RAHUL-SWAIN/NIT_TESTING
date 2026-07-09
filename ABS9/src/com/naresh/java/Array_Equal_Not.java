package com.naresh.java;

import java.util.Arrays;

public class Array_Equal_Not {

	public static void main(String[] args) {
		int[] a = {1,2,3,4,5,6};
		int[] b = {1,2,3,4,5,6};
		
		boolean status = Arrays.equals(a, b);
		if(status==true) {
			System.out.println("Both Array are equal");
		}else {
			System.out.println("Both are not equal");
		}

	}

}
