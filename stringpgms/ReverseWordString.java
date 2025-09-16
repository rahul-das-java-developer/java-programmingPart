package com.jsp.stringpgms;

public class ReverseWordString {

	public static void main(String[] args) {

		String s1 = "java is an oop language";
		String[] a = s1.split(" ");
		String s = "";
		for (int i = a.length - 1; i >= 0; i--) {
			s += a[i];
			if (i > 0)
				s += " ";
		}
		System.out.println(s);
	}

}
