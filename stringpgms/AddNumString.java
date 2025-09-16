package com.jsp.stringpgms;

public class AddNumString {

	public static void main(String[] args) {
		System.out.println(addNumString("ab12c56d4"));
		System.out.println(addNumberString("ab12c56d4"));

	}
	static int addNumString(String s) {
		char[] a=s.toCharArray();
		int i=0;
		int j=a.length-1;
		int sum=0;
		while(i<=j) {
			if(a[i]>='0' && a[i]<='9') {
				sum+=a[i]-'0';
			}
			i++;
		}
		
		return sum;
	}
	
	static int addNumberString(String s) {
		char[] a=s.toCharArray();
		int sum=0;
		for (char c:a) {
			if (c>='0' && c<='9')
			{
				sum+=c-'0';
			}
		}
		return sum;
	}
}
