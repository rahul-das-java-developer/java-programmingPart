package com.jsp.arraypgms;

public class LinearSearch {

	public static void main(String[] args) {
		int[]	a= {4,8,9,1,2,5,6};
		System.out.println(search(a,9));
		System.out.println(search(a,10));

	}
	static int search(int[] a, int e) {
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==e)
			{
				return i;
			}
		
		}
		return -1;
	}

}
