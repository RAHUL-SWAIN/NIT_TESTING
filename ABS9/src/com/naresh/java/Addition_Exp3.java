package com.naresh.java;

public class Addition_Exp3 {
	public void Add(int a,int b) {
		int c = a+b;
		System.out.println("The value Of addition = "+c);
	}
	public void Sub(int d,int e) {
		int f = d - e;
		System.out.println("The substraction value is = "+f);
	}
	public void Div(int g,int h) {
		int i = g/h;
		System.out.println("The Division value is = "+i);
	}
	public void Mul(int l,int m) {
		int n = l*m;
		System.out.println("Multiplecation value is = "+n);
	}
	public static void main(String[] args) {
		Addition_Exp3 obj = new Addition_Exp3();
		obj.Add(20, 22);
		obj.Sub(100, 80);
		obj.Div(100, 20);
		obj.Mul(100, 80);
		
	}

}
