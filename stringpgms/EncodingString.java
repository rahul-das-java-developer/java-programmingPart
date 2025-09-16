package com.jsp.stringpgms;

public class EncodingString {

	public static void main(String[] args) {
		System.out.println(encodedString("rahul", 17));

	}
	static String encodedString(String s,int e) {
		char[] alphabet="abcdefghijklmnopqrstuvwxyz".toCharArray();
		char[] a=s.toCharArray();
		String s1="";
		for(char c:a) {
			s1+=alphabet[((c-'a')+e)%26];
		}
		return s1;
	}

}
