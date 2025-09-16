package com.jsp.stringpgms;

public class CountWord {
	public static void main(String[] args) {
		String s1="banana";
				
		while (s1.length()>0) {
			char c=s1.charAt(0);
			String s2=s1.replace(c+"", "");
			int count=s1.length()-s2.length();
			System.out.println(c+" is present "+count+" times in the given string");
			s1=s2;
			
		}
		
	}
}
