package com.naresh.java;

class Rahul{
	String name = "Selinium";
	public void A() {
		System.out.println(name);
	}
}
class Rahul_1 extends Rahul{
	String name = "With java";
	public void B() {
	
		System.out.println(super.name);
		System.out.println(name);
	}
}

public class Super_Class_Instance_Variable {

	public static void main(String[] args) {
		Rahul_1 obj = new Rahul_1();
		obj.B();

	}

}
