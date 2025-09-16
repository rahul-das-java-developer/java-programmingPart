package com.jsp.stringpgms;

public class RepeatedLetterCountString {

	public static void main(String[] args) {
		String s1="malayalam";	// Expections occures
		char[] a=s1.toCharArray();
		
		int i=0,j=a.length;
		
		while(i<j && (a[i]>='a' || a[i]<='z')) {
			char c=a[i];
			char count='1';
			for(int b=i+1;b<j;b++) {
				
				if(c==a[b])
				{
					if(a[i]==c) a[i]=count++;
					a[b]=count++;
					
				}
				
			}
			i++;
		}
		for(char c:a)
		{
			System.out.print(c);
		}

	}

}
