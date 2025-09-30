package com.jsp.arraypgms;

public class MargeSortArray {

	public static void main(String[] args) {
		int[] a= {9,2,2,6,1,3};
		sort(a);
		for(int e:a) {
			System.out.println(e);
		}

	}
	
	static void sort(int[] a) {
		if(a.length==1)		return;
		int[] left=new int[a.length/2];
		int[] right=new int[a.length-left.length];
		
		int i=0;
		while(i<left.length) {
			left[i]=a[i];
			i++;
		}
		int j=0;
		while(j<right.length) {
			right[j]=a[i];
			j++;
			i++;
		}
		sort(left);
		sort(right);
		marge(left,right,a);
		
	}

	static void marge(int[] a,int[] b, int[] c) {
		int i=0, j=0,k=0;
		while(i<a.length && j<b.length) {
			if(a[i]<b[j]) {
				c[k++]=a[i++];
			}
			else {
				c[k++]=b[j++];
			}
		}
		while(i<a.length) {
			c[k++]=a[i++];
		}
		while(j<b.length) {
			c[k++]=b[j++];
		}
	}
}
