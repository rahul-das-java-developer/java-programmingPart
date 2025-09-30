package com.jsp.arraypgms;

public class BubbleSortArray {

	public static void main(String[] args) {
		int[] a= {4,5,3,6,8,2,9,7,1};
		bubbleSort(a);
		for(int e:a) {
			System.out.println(e);
		}
	} 
	static void bubbleSort(int[] a) {
		for(int i=0;i<a.length-1;i++) {
			for(int j=0;j<a.length-1-i;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}	
	}
}
