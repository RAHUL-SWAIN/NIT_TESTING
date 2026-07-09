package com.naresh.java;

abstract class simhapuri{
	public abstract void keka();
	public abstract void Rathod();
}
class flow extends simhapuri {
	public void keka() {
		System.out.println("Abs - 11");
	}
	public void Rathod() {
		System.out.println("Abs - 12");
	}
}
public class Abstraction_Exp {

	public static void main(String[] args) {
		flow obj = new flow();
		obj.keka();
		obj.Rathod();
	}

}
