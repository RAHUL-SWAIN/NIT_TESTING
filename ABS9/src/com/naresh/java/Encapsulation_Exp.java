package com.naresh.java;

public class Encapsulation_Exp {
private	String Stu_name;
private	int    Stu_Id;
private	int    Stu_Batch;
private	String Stu_Section;

public void Setname(String name) {
	this.Stu_name=name;
}
public String getname() {
	return Stu_name;
}
//Same we need to USe for Stu_Id
public void Setid(int ids) {
	this.Stu_Id=ids;
}
public int getid() {
	return Stu_Id;
}
public void Setbatch(int batches) {
	this.Stu_Batch=batches;
}
public int getbatch() {
	return Stu_Batch;
}
public void SetSection(String Section) {
	this.Stu_Section=Section;
}
public String getSection() {
	return Stu_Section;
}
	
	public static void main(String[] args) {
		Encapsulation_Exp obj = new Encapsulation_Exp();
		obj.Setname("Rahul");
		obj.Setid(1);
		obj.Setbatch(3);
		obj.SetSection("Section - A");
		
		System.out.println(obj.getname());
		System.out.println(obj.getid());
		System.out.println(obj.getbatch());
		System.out.println(obj.getSection());

	}

}
