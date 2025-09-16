package com.jsp.stringpgms;

public class BalancedString {

	public static void main(String[] args) {
		String s="[ab{c}(h)ds{(ede)}]";
		if(isBalanced(s)) {
			System.out.println("It is a Balanced String.");
		}
		else {
			System.out.println("It is not a Balanced String.");

		}
	}
	static boolean isBalanced(String s) {
		char[] a=s.toCharArray();
		String s1="";
		for(char c:a) {
			if(c=='(' || c==')' || c=='{' || c=='}' || c=='[' || c==']')
			{
				s1+=c;
			}
			while(s1.contains("()") || s1.contains("{}") || s1.contains("[]")) {
				s1=s1.replace("()", "");
				s1=s1.replace("{}", "");
				s1=s1.replace("[]", "");
				
			}
		}
		return s1.length()==0;
	}

}
