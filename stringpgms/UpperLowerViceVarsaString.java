package com.jsp.stringpgms;

public class UpperLowerViceVarsaString {

	public static void main(String[] args) {
		String s1="java IS eaSy";
		char[] a=s1.toCharArray();
		int i=0;
		int j=a.length-1;
		String result="";
		
		while(i<=j) {
			String c="";
			
			if(a[i]>='a' && a[i]<='z')
			{
				c+=a[i];
				result+=c.toUpperCase();
				
			}
			else if(a[i]>='A' && a[i]<='Z') 
			{
				
				c+=a[i];
				result+=c.toLowerCase();
			}
			else
			{
				result+=a[i];
			}
			i++;
		}
		System.out.println(result);
	}
}
