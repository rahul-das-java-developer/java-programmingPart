package com.jsp.stringpgms;

public class ReplaceString {

	public static void main(String[] args) {
		String s1="javadeveloper";
		String s2=s1.replace("java", "python");
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s1.replace('a', '@'));
		System.out.println(s1.replace("e", ""));
		System.out.println(s1.replace("x", "z"));
	}

	
}
