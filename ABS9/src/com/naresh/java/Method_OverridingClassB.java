package com.naresh.java;

public class Method_OverridingClassB extends Method_overridingClassA {
	public void Automation (String name, int a) {
		System.out.println(name);
		System.out.println(a);
	}
	public void Automation (String name2, String name3) {
		System.out.println(name2);
		System.out.println(name3);
	}
	public void Automation (int name4, String name5 ) {
		System.out.println(name4);
		System.out.println(name5);
	}
	
	public static void main(String[] args) {
		Method_OverridingClassB obj = new Method_OverridingClassB();
		obj.Automation(14, "Java");
		obj.Automation("PyChan", "Ruby");
		obj.Automation("Selenium", 20);

	}

}
