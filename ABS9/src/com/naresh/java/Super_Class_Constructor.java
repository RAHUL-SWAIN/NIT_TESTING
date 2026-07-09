package com.naresh.java;

class Darpa{
	Darpa(){
		System.out.println("This is constructor Parent class");
	}
}
class Darpa_1 extends  Darpa{
	Darpa_1(){
		super();
		System.out.println("This is child class Constructor");
	}
}

public class Super_Class_Constructor {

	public static void main(String[] args) {
		Darpa_1 obj = new Darpa_1();

	}

}
