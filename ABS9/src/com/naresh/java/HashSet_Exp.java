package com.naresh.java;

import java.util.HashSet;

public class HashSet_Exp {

	public static void main(String[] args) {
		//Synax of HashSet
		HashSet<Integer> Emp_id = new HashSet<Integer>(); 
		
		//Store the Emp_ids:
		Emp_id.add(11);
		Emp_id.add(12);
		Emp_id.add(13);
		Emp_id.add(14);
		Emp_id.add(15);
		Emp_id.add(14);
		
		//Print the all Emp_ids value
		for(Integer id:Emp_id) {
			System.out.println("This is the Emp_id : " + id);
		}
		
		//Remove the id
		Emp_id.remove(15);
		for(Integer ids:Emp_id) {
			System.out.println(ids);
		}
		
		//Condition Wise :
		
		if(Emp_id.contains(15)) {
			System.out.println("This data is  available");
		}else {
			System.out.println("This data is not available");
		}

	}

}
