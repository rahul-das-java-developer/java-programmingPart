package com.jsp.stringpgms;

public class AllPossiblePalindromeString {

	public static void main(String[] args) {

		String s1="Madam";
		for(int i=0;i<s1.length()-1;i++) 
		{
			for (int j=i+1;j<s1.length();j++)
			{
				if (isPalindromeString(s1,i,j))
				{
					System.out.println(s1.substring(i,j+1));
				}
			}
		}
	}
	static boolean isPalindromeString(String s,int start,int end) {
		s=s.toLowerCase();
		char[] a=s.toCharArray();
		int i=start;
		int j=end;
		
		while(i<j) {
			if (a[i]!=a[j]) return false;
			i++;
			j--;
		}
		return true;
	}
}
