package com.jsp.stringpgms;

public class ReverseLetterofWordString {

	public static void main(String[] args) {

		String s1="java is easy";
		String[] a=s1.split(" ");
		
		int i=0,j=a.length-1;
		String s2="";
			
		while(i<=j) {
				
			/*
			 
			 ***Without Using Method***
			
			char[] word=a[i].toCharArray();
			int k=0, len=word.length-1;
			while(k<=len)
			{
				char temp=word[k];
				word[k]=word[len];
				word[len]=temp;
				k++;
				len--;
			}
			s2+=new String(word);
			
			*/
			
			s2+=revLetterOfWord(a[i]);
			if (i<j)	s2+=" ";
			i++;			
		}
		System.out.println(s2);	
		
	}
	
	static String revLetterOfWord(String s) {
		
		char[] a=s.toCharArray();
		
		int i=0,j=a.length-1;
		while(i<=j) {
			char temp=a[i];
			a[i]=a[j];
			a[j]=temp;
			i++;
			j--;
		}
		return new String(a);
		
	}

}
