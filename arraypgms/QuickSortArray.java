package com.jsp.arraypgms;

public class QuickSortArray {

	public static void main(String[] args) {
		int[] a= {4,2,9,4,1,7,8};
		sort(a);
		for (int e:a) {
			System.out.println(e);
		}

	}
	static void sort(int [] a) {
		sort(a,0,a.length-1);
		
	}
	
	
	static void sort(int [] a, int start, int end) {
		if(start>=end)	return;
		int i=start;
		int j=end;
		int pivot=a[(start+end)/2];
		while(i<=j)
		{
			while(a[i]<pivot)	i++;
			while(a[j]>pivot)	j--;
			if(i<=j) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
				i++;
				j--;
				
			}
		}
		sort(a,start,j);
		sort(a,i,end);
	}

}
