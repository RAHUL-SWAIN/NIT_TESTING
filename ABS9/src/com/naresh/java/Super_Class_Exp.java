package com.naresh.java;

class First{
	
	public void Abc() {
		System.out.println("Selinium");
	}
	public void cde() {
		System.out.println("i am Pychan");
	}
}
class Second extends First{
	
	public void Abc() {
		super.Abc();
		System.out.println("Java ");
	}
	public void de() {
		super.cde();
		System.out.println("Python");
	}
}


public class Super_Class_Exp {

	public static void main(String[] args) {
		Second obj = new Second();
		
		obj.Abc();
		
		obj.de();

	}

}
