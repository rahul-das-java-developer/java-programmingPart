package com.jsp.arraypgms;

public class UnsortedArrayMarge {

	public static void main(String[] args) {
		int[] a= {4,9,1,2,6};
		int[] b= {3,8,5,7,10};
		
		int[] c = new int[a.length+b.length];
		int i=0;
		while(i<a.length) {
			int j=i-1;
			while(j>=0 && c[j]>a[i]) {
				c[j+1]=c[j];
				j--;
			}
			c[j+1]=a[i];
			i++;
					
		}
		i=0;
		while(i<b.length) {
			int j=a.length-1+i;
			while(j>=0 && c[j]>b[i]) {
				c[j+1]=c[j];
				j--;
			}
			c[j+1]=b[i];
			i++;
		}
		
		for(int e:c) {
			System.out.println(e);
		}

	}

}
