package com.jsp.stringpgms;

public class Question {

	public static void main(String[] args) {
		System.out.println(addNums("a12b356c9"));
	}
	static int addNums(String s) {
		char[] a=s.toCharArray();
		int i=0;
		int sum=0;
		while (i<a.length) 
		{
			int n=0;	
			while(i<a.length && a[i]>='0' && a[i]<='9')
			{
				n=(n*10)+(a[i]-'0');
				i++;
			}				
			sum+=n;
			i++;
		}
		return sum;
	}
}
