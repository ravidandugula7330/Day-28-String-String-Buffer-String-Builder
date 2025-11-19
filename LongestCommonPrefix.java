package com.codegnan.stringexamples;

import java.util.Scanner;

public class LongestCommonPrefix {
	
	public static void main(String[] args) {
		//form end user
		Scanner scanner=new Scanner(System.in);
		//read inputs
		String s1=scanner.nextLine();
		String s2=scanner.nextLine();
		//
		StringBuilder prefix=new StringBuilder();
		
		//finding minimum length of the two strings
		int minlen=Math.min(s1.length(),s2.length());
		//comparing characters
		for(int i=0;i<minlen;i++) {
			if(s1.charAt(i)==s2.charAt(i)) {
				prefix.append(s1.charAt(i));
			}else {
				break;
			}
	}
		System.out.println(prefix.toString());
}
}
