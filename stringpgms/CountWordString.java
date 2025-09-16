package com.jsp.stringpgms;

public class CountWordString {

	public static void main(String[] args) {
		String s="helloworld";
		char[]	a=s.toCharArray();
		for(int i=0;i<a.length;i++) {
			
			int count=1;
			if(a[i]=='\u0000') continue;
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j]) {
					count++;
					a[j]='\u0000';
				}
			}
			
			
			System.out.println(a[i]+" = "+count+" times");
		}

	}

}
