package com.naresh.java;

import java.util.Arrays;

public class Bobble_Sort_Exp {

	public static void main(String[] args) {
		int[] a = {4,5,7,1,3,2,9};
		System.out.println("Before Sorting : "+Arrays.toString(a));
		
		//Arrays.parallelSort(a);
		Arrays.sort(a);
		System.out.println("After Sorting :"+Arrays.toString(a));

	}

}
