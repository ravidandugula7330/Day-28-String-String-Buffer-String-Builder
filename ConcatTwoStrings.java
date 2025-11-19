package com.codegnan.stringexamples;

import java.util.Scanner;

public class ConcatTwoStrings {
	String s1;
	String s2;

	public static void main(String[] args) {
		//From end User
		Scanner scanner=new Scanner(System.in);
		//read inputs
		String s1=scanner.nextLine();
		String s2=scanner.nextLine();
		//concating with seperator
		String result=s1+s2;
		System.out.println(result);
		scanner.close();
		
	}

}
