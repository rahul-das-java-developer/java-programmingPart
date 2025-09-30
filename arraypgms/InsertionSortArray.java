package com.jsp.arraypgms;

public class InsertionSortArray {

	public static void main(String[] args) {
		int[] a= {3,6,9,1,8,2,4,5,7};
		insertionSort(a);
		for(int e:a) {
			System.out.println(e);
		}
	}
	static void insertionSort(int[] a) {
		for(int i=1;i<a.length;i++) {
			int key=a[i];
			int j=i-1;
			while(j>=0 && a[j]>key) {
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=key;
		}
	}

}
