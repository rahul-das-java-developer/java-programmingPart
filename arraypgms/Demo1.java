package com.jsp.arraypgms;

public class Demo1 {

	public static void main(String[] args) {
		int[] a= {10,20,30};
		m1(a);
		for(int e:a) {
			System.out.println(e);
		}
	}
	static void m1(int[] a) {
		for(int i=0;i<a.length;i++) {
			a[i]++; 
		}
		System.out.println("m1() completed");
	}
}
