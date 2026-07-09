package com.naresh.java;

class java{
	public void Core() {
		System.out.println("This final method");
	}
}
class Ruby extends java {
	
	//final int a =24;
	public void Core() {
		System.out.println("This is not final method");
	}
}
public class Final_Exp {

	public static void main(String[] args) {
		Ruby obj = new Ruby();
		obj.Core();
		

	}

}
