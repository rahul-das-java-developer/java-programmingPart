package com.jsp.stringpgms;

public class AnagramWord {
	public static void main(String[] args) {
		if (isAnagram("silent", "Listen"))
			System.out.println("Given Strings are Anagram");
		else
			System.out.println("Given Strings are not Anagram");

	}

	static boolean isAnagram(String s1, String s2) {
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();

		while (true) {
			if (s1.length() != s2.length())
				return false;
			if (s1.length() == 0 && s2.length() == 0)
				return true;

			char c = s1.charAt(0);
			s1 = s1.replace(c + "", "");
			s2 = s2.replace(c + "", "");
		}

	}
}
