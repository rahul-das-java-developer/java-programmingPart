package com.jsp.arraypgms;

public class SecondSmallestElementArray {

	public static void main(String[] args) {
		int[] a= {6,8,2,3,7,5};
		int s1=a[0], s2=a[0];
		
		for(int i=1;i<a.length;i++) {
			if(a[i]<s1) {
				s2=s1;
				s1=a[i];
			}
			else if(a[i]<s2 || s1==s2){
				s2=a[i];
			}
		}
		System.out.println("The second highest element of the Array is: "+s2);

	}

}
