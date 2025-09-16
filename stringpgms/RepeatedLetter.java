package com.jsp.stringpgms;

public class RepeatedLetter {
	public static void main(String[] args) {
		String s="aaabbcjjskk";
		char[] a=s.toCharArray();
		
		
		int i=0;
		while(i<a.length) {
			char c=a[i];
			String s2=""+c;
			i++;
			while(i<a.length && a[i]==c) {
				s2+=a[i];
				i++;
			}
			if(s2.length()>1)
			{
				System.out.println(s2);
			}
		}
		
	}
}
