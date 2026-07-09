package com.naresh.java;

public class Method_Overloading_Exp {
	public void Selinium(int a, String name){
		System.out.println(a);
		System.out.println(name);
	}
	public void Selinium(String name1, String name2) {
		System.out.println(name1);
		System.out.println(name2);
	}
	public void Selinium(int b,int c) {
		System.out.println(b);
		System.out.println(c);
	}

	public static void main(String[] args) {
		Method_Overloading_Exp obj = new Method_Overloading_Exp();
		obj.Selinium(12, 18);
		obj.Selinium(17, "Automation");
		obj.Selinium("Java", "Pychan");
	}

}
