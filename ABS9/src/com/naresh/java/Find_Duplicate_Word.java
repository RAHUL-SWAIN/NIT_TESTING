package com.naresh.java;

public class Find_Duplicate_Word {

	public static void main(String[] args) {
	  //Store the Data
		String[] name = {"Python","Java","Selinium","Java"};
	  //Verify the data true/false
		boolean temp = false;
		
		for(int i=0;i<name.length;i++) {
			
			for(int j=i+1;j<name.length;j++) {
				
				if(name[i]==name[j]) {
					System.out.println(name[i]);
					 temp =true;
				}
			}
		}
		

	}

}
