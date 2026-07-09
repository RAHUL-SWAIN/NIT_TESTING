package com.naresh.java;

public class Multilevel_inheritance_ClassB extends Multilevel_inheritance_ClassA {
		String name = "Selenium is very easy tools";
		String name1 = "Without practice it's very defficult";
	
	public static void main(String[] args) {
		Multilevel_inheritance_ClassB obj = new Multilevel_inheritance_ClassB();
		obj.Add();
		obj.Sub(234, 134);
		System.out.println(obj.name);
	}

}
