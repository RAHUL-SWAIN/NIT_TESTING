package do_practice.java;

public class Class_B extends Class_A   {
	
	String d = "2nd Method";
	
	public void Div() {
		int f = 45/9;
		System.out.println("Addition value is = "+f);
	}
	
	public static void main(String[] args) {
		Class_B obj = new Class_B();
		
		obj.Add();
		obj.Sub(1134, 234);
		System.out.println(obj.Mul());
		
	
		
	}

}
