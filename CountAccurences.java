package com.codegnan.stringexamples;

import java.util.Scanner;

public class CountAccurences {

	
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			String name=sc.nextLine();
			char ch=sc.next().charAt(0);
			int start=sc.nextInt();
			int end=sc.nextInt();
			int count=0;
			for(int i=start;i<=end;i++) {
				if(name.charAt(i)==ch) {
					count++;
				}
			}
			System.out.println(count);
			
		}
	}


