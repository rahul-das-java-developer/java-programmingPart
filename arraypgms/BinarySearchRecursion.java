package com.jsp.arraypgms;

public class BinarySearchRecursion {

	static int[]	arr;
	static int ele;
	
	public static void main(String[] args) {
		int[]	a= {2,3,3,5,6,7,9,11};
		System.out.println(binarySearchRec(a,9));
		System.out.println(binarySearchRec(a,4));


	}
	static int binarySearchRec(int[] a, int e) {
		arr=a;
		ele=e;
		return binarySearchRec(0,arr.length-1);
	}
	static int binarySearchRec(int start, int end) {
		if(start > end)	return -1;
		int mid=(start + end)/2;
		if(ele==arr[mid])	return	mid;
		else if(ele < arr[mid])	return	binarySearchRec(start,mid-1);
		else return	binarySearchRec(mid+1,end);
	}
	

}
