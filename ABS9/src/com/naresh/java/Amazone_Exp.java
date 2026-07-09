package com.naresh.java;

public class Amazone_Exp {
	public void All() {
		int a = 23;
		int b = 34;
		int c = a+b;
		System.out.println("Addition Value = "+c);			
	}
	public void MiniTV() {
		int d = 23;
		int e = 12;
		int f = d-e;
		System.out.println("Substraction Value = "+f);
	}
	public void Sell() {
		int g = 72;
		int h = 9;
		int j = g/h;
		System.out.println("Division value = " +j);
	}
	public void Bestsellers() {
		int k = 45;
		int l = 4 ;
		int m = k*l;
		System.out.println("Multiplecation Value = " +m);
	}
	public static void main(String[] args) {
		Amazone_Exp obj = new Amazone_Exp();
		obj.All();
		obj.MiniTV();
		obj.Sell();
		obj.Bestsellers();

	}

}
