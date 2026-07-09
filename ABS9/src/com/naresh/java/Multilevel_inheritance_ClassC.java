package com.naresh.java; 

public class Multilevel_inheritance_ClassC extends Multilevel_inheritance_ClassB{
	
	String name2="Selinium with java";
	
	public static void main(String[] args) {
		Multilevel_inheritance_ClassC obj2 = new Multilevel_inheritance_ClassC();
		
		System.out.println(obj2.Div());
		obj2.Mul();
				
		System.out.println(obj2.name1);
		System.out.println(obj2.name2);
		

	}

}
