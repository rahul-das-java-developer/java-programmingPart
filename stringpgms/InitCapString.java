package com.jsp.stringpgms;

public class InitCapString {
	public static void main(String[] args) {
		String s1="javA IS eAsY";
		String[] a=s1.split(" ");
		String result="";
		int i=0; int j=a.length-1;
		
		while(i<=j) {
			result+=initCap(a[i]);
			if(i<j) result+=" ";
			i++;
		}
		System.out.println(result);	
	}
	
	static String initCap(String s) {
		char[] a=s.toCharArray();
		String result="";
		for(int c=0; c<a.length; c++) {
			String letter="";
			if(c==0) {
				letter+=a[c];
				result+=letter.toUpperCase();
			}
			else {
				letter+=a[c];
				result+=letter.toLowerCase();
			}
		}
		return result;
	}
}
