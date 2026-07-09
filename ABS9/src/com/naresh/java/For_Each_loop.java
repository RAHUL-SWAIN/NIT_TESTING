package com.naresh.java;

public class For_Each_loop {
	public void For_Each() {
		//int[] d= {2,4,3,8,9,5,7,1};
		 String[] d= {"Selinium","Java","Ruby","PyChan"};
		
		for(String c:d) {
			System.out.println(c);
		}
	}

	public static void main(String[] args) {
		For_Each_loop obj= new For_Each_loop();
		obj.For_Each();


	}

}
