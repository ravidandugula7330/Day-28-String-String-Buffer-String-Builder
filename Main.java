package com.codegnan.stringexamples;

public class Main {

	/*public static void main(String[] args) {
		String s=new String("codegnan");
		s.concat("solutions");
		System.out.println(s);//codegnan

	}*/
	/*public static void main(String[] args) {
		StringBuilder s=new StringBuilder("codegnan");
		s.append("solutions");
		System.out.println(s);//codegnansolutions

	}*/

	/* static void main(String[] args) {
		String s1=new String("malli");
		String s2=new String("malli");
		System.out.println(s1.equals(s2));//true
		System.out.println(s1==s2);//false
	}*/
	/*public static void main(String[] args) {
		StringBuilder s1=new StringBuilder("malli");
		StringBuilder s2=new StringBuilder("malli");
		System.out.println(s1.equals(s2));//false
		System.out.println(s1==s2);//false
	}*/
	/*public static void main(String[] args) {
		String s1=new String("codegnan");
		String s2=new String("codegnan");
		String s3="codegnan";
		String s4="codegnan";
		System.out.println(s1.equals(s2));//true
		System.out.println(s2.equals(s4));//true
		System.out.println(s1==s2);//false
		System.out.println(s2==s4);//false
		System.out.println(s3==s4);//true
	}*/
	public static void main(String[] args) {
		String s1=new String("spring");
		s1.concat("fall");
		s1=s1+"winter";
		String s2=s1.concat("summer");
		System.out.println(s1);//springwinter
		System.out.println(s2);//springwintersummer
	}
}
