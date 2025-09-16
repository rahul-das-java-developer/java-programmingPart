package com.jsp.stringpgms;

public class IndexOfString {
	public static void main(String[] args) {
		String s="developer";
		System.out.println(s.indexOf('e'));//1
		System.out.println(s.indexOf('a'));//-1
		System.out.println(s.indexOf("op"));//5
		System.out.println(s.indexOf("abc"));//-1
		System.out.println(s.indexOf('e',4));//7
		System.out.println(s.indexOf('v',5));//-1
		System.out.println(s.indexOf("op",4));//5
		System.out.println(s.indexOf("",4));//4
		
	}
}
