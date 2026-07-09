package do_practice.java;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class Abstraction{
	
	
public static void main(String[] args) {
	
	String name = "rahul swain";
	
	String str = "";
	
	int count = name.length();
	
	for(int i=count-1;i>=0;i--) {
		str = str+name.charAt(i);
	}
	System.out.println(str);
	
}
}
	

