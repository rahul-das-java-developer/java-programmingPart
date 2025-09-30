package com.jsp.arraypgms;

public class SmallestElementArray {

	public static void main(String[] args) {
		int[] a= {6,8,2,3,7,5};
		int smallest=a[0];
		
		for(int i=1;i<a.length;i++) {
			if(a[i]<smallest) {
				smallest=a[i];
			}
		}
		System.out.println(smallest);		

	}

}
