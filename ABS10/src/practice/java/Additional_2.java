package practice.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Additional_2 {
	
	public void Asds() {
		int num = 212;
		
		int cond = num;
		
		int rev = 0;
		while(num!=0) {
			rev = rev*10+num%10;
			num = num/10;
		}
		
		
		if(cond==rev) {
			System.out.println("pilindram");
		}else {
			System.out.println("not a pilindram");
		}
	}
	
	
	public static void main(String[] args) throws IOException {
		Additional_2 obj = new Additional_2();
		
		obj.Asds();

	}

}
