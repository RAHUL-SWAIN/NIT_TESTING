package com.naresh.java;

public class Constructor_Exp {
	
	Constructor_Exp(int a,int b){
		int d=a;
		int f=b;
		System.out.println(d+f);
	}
	public void Hi() {
		System.out.println("Hello");
	}
	
	

	public static void main(String[] args) {
		Constructor_Exp x = new Constructor_Exp(12,12);
		Constructor_Exp y = new Constructor_Exp(14,14);

	}

}
