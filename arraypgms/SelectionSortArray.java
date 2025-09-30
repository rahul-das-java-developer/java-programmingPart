package com.jsp.arraypgms;

public class SelectionSortArray {

	public static void main(String[] args) {
		int[] a= {4,5,2,6,7,3,9,8};
		selectionSort(a);
		for(int e:a) {
			System.out.println(e);
		}

	}
	
	static void selectionSort(int[] a) {
		for(int i=0;i<a.length-1;i++) {
			int min=i;
			for(int j=i+1;j<a.length;j++) {
				if(a[j]<a[min])	 min=j;
			}
			int temp=a[min];
			a[min]=a[i];
			a[i]=temp;
		}
	}

}
