package com.codegnan.stringexamples;

import java.util.Scanner;

public class StringStartsWithPrefix {
	String mainString;
	String prefix;

	public static void main(String[] args) {
		//from end user
		Scanner scanner=new Scanner(System.in);
		//read inputs
		String mainString=scanner.nextLine();
		String prefix=scanner.nextLine();
		
		//checking prefix with startsWith(prefix) method
		if(mainString.startsWith(prefix)) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}

	}

}
