package com.codegnan.stringexamples;

import java.util.Scanner;

public class ComparingTwoStrings {
	String s1;
	String s2;

	public static void main(String[] args) {
		//from end user
		Scanner scanner=new Scanner(System.in);
		//read inputs
		String s1=scanner.nextLine();
		String s2=scanner.nextLine();
		
		//method to Lexicographical compare two strings
		int result=s1.compareToIgnoreCase(s2);
		//converting result into -1,0,1
		
		if(result<0) {
			System.out.println("-1");
		}else if(result>0) {
			System.out.println("1");
		}else {
			System.out.println("0");
		}

	}

}
