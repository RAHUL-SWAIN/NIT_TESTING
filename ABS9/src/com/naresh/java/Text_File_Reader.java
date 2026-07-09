package com.naresh.java;

import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;

public class Text_File_Reader {

	public static void main(String[] args) throws IOException {
		//create the obj File Reader
		FileReader fl = new FileReader("C:\\Users\\hp\\Downloads\\CREATE DATABASE ABC.txt");
		
		//create the object for BufferedReader
		BufferedReader br = new BufferedReader(fl);
		
		//create the empty object
		String str;
		
		//read the data from text file
		while((str=br.readLine())!=null) {
			System.out.println(str);
		}

	}

}
