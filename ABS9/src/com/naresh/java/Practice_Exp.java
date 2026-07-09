package com.naresh.java;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Practice_Exp {
	
		
		
	
	public static void main(String[] args) {	
		String name = " automation selinium java python";
		
		String replace = name.replaceAll(" ", " ").trim();
		
		String[] word = replace.split(" ");
		
		for(String words:word) {
			System.out.println("This word first letter is = "+words.substring(0,1).toUpperCase()
					+words.substring(1,words.length()));
			
			
		}
		
		
		

			}
		
		}

