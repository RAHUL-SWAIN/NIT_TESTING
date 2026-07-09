package do_practice.java;

public class Class_C extends Class_A{
	
	String q = "3rd method";
	String w = "3rd Method of b";
	
	
	
	public static void main(String[] args) {
		Class_C obj = new Class_C();
		
		obj.Add();
		obj.Mul();
		
		System.out.println(obj.Mul());
		
		
		System.out.println(obj.q);
	}

}
