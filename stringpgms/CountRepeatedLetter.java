package com.jsp.stringpgms;

public class CountRepeatedLetter {
	public static void main(String[] args) {
		String s="aaaabbcccdee";
		char[] a=s.toCharArray();
		
		int i=0;
		while (i<a.length) {
			char c=a[i];
			
			int count=0;
			String s1=""+c;
			count++;
			i++;
			while(i<a.length && a[i]==c) {
				count++;
				i++;
			}
			// if(count>1)
				System.out.print(count+s1);
			
		}
	}
}
