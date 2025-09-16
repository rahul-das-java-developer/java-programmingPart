package com.jsp.stringpgms;

public class ReverseString {

	public static void main(String[] args) {
		String str="rahul";
		System.out.println(reverseString(str));
		
		
	}
	
	static String reverseString(String s) {
		char[] arr=s.toCharArray();
		int st=0;
		int end=arr.length-1;
		while(st<end) {
			char temp=arr[st];
			arr[st]=arr[end];
			arr[end]=temp;
			st++;
			end--;
		}
		return new String(arr);
	}

}
