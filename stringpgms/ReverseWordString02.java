package com.jsp.stringpgms;

public class ReverseWordString02 {

	public static void main(String[] args) {
		String s1="java is an oop language";
		char[] a=s1.toCharArray();
		String s2="";
		int i=a.length-1;
		int j=a.length-1;
		while (i>=0) {
			while(i>=0 && a[i]!=' ') {
				i--;
			}
			String temp="";
			int k=i+1;
			while(k<=j) {
				temp+=a[k];
				k++;
			}
			s2+=temp;
			if(i>0) s2+=" ";
			j=--i;
		}
		System.out.println(s2);
	}
}
