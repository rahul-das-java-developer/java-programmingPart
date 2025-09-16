package com.jsp.stringpgms;

public class SplitString {
	public static void main(String[] args) {
		String s1="java is an oop language";
		String[] a=s1.split("an");
		
		for (String s:a) {
			System.out.println(s);
		}
	}
}
