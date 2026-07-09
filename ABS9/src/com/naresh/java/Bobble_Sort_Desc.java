package com.naresh.java;

import java.util.Arrays;
import java.util.Collections;

public class Bobble_Sort_Desc {

	public static void main(String[] args) {
		Integer[] a = {3,4,1,2,7,6,9,8};
		   System.out.println("Before Descending Order = "+Arrays.toString(a));
		   
		   Arrays.sort(a);
		   System.out.println("Ascending Order = "+Arrays.toString(a));
		   
		   Arrays.sort(a,Collections.reverseOrder());
		   System.out.println("After Descending Order = "+Arrays.toString(a));

	}

}
