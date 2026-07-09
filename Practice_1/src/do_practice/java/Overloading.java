package do_practice.java;

public class Overloading{
	public void Over(int a, String name) {
		System.out.println(a);
		System.out.println(name);
	}
	
	public void Over(String name2, String name3) {
		System.out.println(name2);
		System.out.println(name3);
	}
	public void Over(String name4, int name5) {
		System.out.println(name4);
		System.out.println(name5);
	}
	
	public static void main(String[]args) {
		Overloading obj = new Overloading();
		
		obj.Over(12, "first");
		obj.Over("Second", "Third");
		obj.Over("fourth", 13);
	}
}