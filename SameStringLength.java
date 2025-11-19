package com.codegnan.stringexamples;

import java.util.Scanner;

public class SameStringLength {
	String s1;
	String s2;

	public static void main(String[] args) {
		//from end user
		Scanner scanner=new Scanner(System.in);
		//reading inputs
		String s1=scanner.nextLine();
		String s2=scanner.nextLine();
		
		//to check lengths are equal with length method()
		if(s1.length()==s2.length()) {
			System.out.println("YES");
		}else {
			System.out.println("NO");
		}
	}

}
