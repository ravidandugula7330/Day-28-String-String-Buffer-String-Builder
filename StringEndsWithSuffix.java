package com.codegnan.stringexamples;

import java.util.Scanner;

public class StringEndsWithSuffix {
	String mainString;
	String suffix;
	public static void main(String[] args) {
	//from end user
		Scanner scanner=new Scanner(System.in);
		//read inputs
		String mainString=scanner.nextLine();
		String suffix=scanner.nextLine();
		
		//checking word ends with suffix using endsWith method()
		if(mainString.endsWith(suffix)) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
			}
		
	}

}
