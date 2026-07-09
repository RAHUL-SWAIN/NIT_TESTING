package com.naresh.java;

public class Finally_Exp {

	public static void main(String[] args) {
			try {
				int a = 35/0;
				System.out.println(a);
				
			}catch(Exception e) {
				System.out.println("This is Airitimatical Problem");
				
			}finally {
				System.out.println("This is Expected code");
			}

	}

}
