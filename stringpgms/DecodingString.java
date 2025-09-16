package com.jsp.stringpgms;

public class DecodingString {

	public static void main(String[] args) {
		System.out.println(decodedString("irylc",17));
		
	}
	static String decodedString(String s,int e) {
		char[] alphabet="abcdefghijklmnopqrstuvwxyz".toCharArray();
		char[] a=s.toCharArray();
		
		String s1="";
		for(char c:a) {
			int n=(c-'a')-e;
			
			if(n<0) 	n=26+n;
			
			s1+=alphabet[n%26];
		}
		return s1;
	}

}
