package com.jsp.stringpgms;

public class DltDuplicateWordString {

	public static void main(String[] args) {
		String s1="java is very very is easy java";
		String[] a=s1.split(" ");
		String res="";
		
		for(int i=0; i<a.length;i++) {
			if(a[i]==" ")	continue;
			for(int j=i+1;j<a.length;j++) {
				if (a[i].equals(a[j]))
				{
					a[j]=" ";
					
				}
			}
			res+=a[i];
			if(i<a.length)	res+=" ";
			
		}
		System.out.println(res);

	}

}
