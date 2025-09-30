package com.jsp.arraypgms;

import java.util.Arrays;

public class ArrayCopy {

	public static void main(String[] args) {
		int[]	a= {30,4,24,1,45,2,7};
		String s=Arrays.toString(a);
		System.out.println(s);
		
		System.out.println("-------------------------");
		
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		
		System.out.println("-------------------------");
		
		int[]	arr1= {1,2,3,4,5,6,7,8};
		int[]	arr2=new int[10];
		System.out.println(Arrays.toString(arr2));
		System.arraycopy(arr1, 1, arr2, 4, 3);
		System.out.println(Arrays.toString(arr2));
		
		System.out.println("-------------------------");
		
		System.arraycopy(arr1, 1, arr1, 2, 3);
		System.out.println(Arrays.toString(arr1));
		

	}

}
