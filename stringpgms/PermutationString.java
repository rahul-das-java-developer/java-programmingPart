package com.jsp.stringpgms;

public class PermutationString {
	public static void main(String[] args) {
		String s1="abc";
		permutationString(s1,0,s1.length()-1);
		
	}
	
	static String swapLetter(String s,int i,int j) {
		char[] a=s.toCharArray();
		char temp=a[i];
		a[i]=a[j];
		a[j]=temp;
		
		return new String(a);
	}
	
	static void permutationString(String s,int start,int end) {
		if (start==end) 
		{
			System.out.println(s);
			return;
		}
		
		for(int i=start;i<=end;i++) 
		{
			String s1=swapLetter(s,start,i);
			permutationString(s1,start+1,end);
		}
		
	}
}
