package com.jsp.stringpgms;

public class AnagramMe {

	public static void main(String[] args) {
		String s1 = "LISTEN";
		String s2 = "SILENT";

		if (isAnagram(s1, s2)) {
			System.out.println("Given string are Anagram!");
		} else {
			System.out.println("Given string are not Anagram!");

		}
	}
	
	//Recursion
	
	public static boolean isAnagram(String s1, String s2) {
		
		if (s1.length() != s2.length())
			return false;
		if (s1.length() == 0 && s2.length() == 0)
			return true;
		
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
				
		char c=s1.charAt(0);
		s1=s1.replace(c+"", "");
		s2=s2.replace(c+"", "");
		
		return isAnagram(s1, s2);

	}

}
