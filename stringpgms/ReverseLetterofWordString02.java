package com.jsp.stringpgms;

public class ReverseLetterofWordString02 {

	public static void main(String[] args) {
		String s1 = "java is easy";
		char[] a = s1.toCharArray();

		int i = 0;
		int j = a.length - 1;
		int m = 0;
		String result = "";

		while (i <= j) {

			while (i <= j && a[i] != ' ')
				i++;

			String temp = "";
			for (int k = i - 1; k >= m; k--) {
				temp += a[k];
			}
			result += temp;
			if (i < j)
				result += " ";

			m = ++i;

		}

		System.out.println(result);
	}

}
