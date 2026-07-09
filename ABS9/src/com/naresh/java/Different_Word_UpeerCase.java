package com.naresh.java;

public class Different_Word_UpeerCase {

	public static void main(String[] args) {
	 //Store the Expected Data
		String name = " automation java pychan selinium web drive";
	 //Remove the Spaces by using Trim
		String replac = name.replaceAll("{2},"," ").trim();
		
	//Split the name one by one 
		String[] word = replac.split(" ");
		
	//once the split we don't have idea about order 
	// Print the First letter remaining same
		for(String words:word) {
			System.out.println("The First letter is = "+words.substring(0,1).toUpperCase()
					+words.substring(1,words.length())+" ");
		}

	}

}
