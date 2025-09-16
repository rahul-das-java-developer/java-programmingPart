package com.jsp.stringpgms;

public class LargestWordString {

	public static void main(String[] args) {
		String str = "Java is an object oriented programming language";
		String[] a = str.split(" ");
		int maxLength = a[0].length();
		String maxWord = a[0];
		for (String s : a) {
			if (s.length() > maxLength) {
				maxLength = s.length();
				maxWord = s;
			}
		}
		System.out.println(
				"The largest word in the string is: " + maxWord + " and the length of the word is: " + maxLength);

	}

}
