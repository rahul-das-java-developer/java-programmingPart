package com.jsp.arraypgms;

public class TwoDimArray {

	public static void main(String[] args) {

		int[][] a= new int[4][];
		a[0]=new int[5];
		a[1]=new int[4];
		a[2]=new int[3];
		a[3]=new int[2];
		
		for(int[] temp:a) {
			for(int e:temp) {
				System.out.print(e+"\t");
			}
			System.out.println();
		}
		System.out.println("-------------------------------");
		
		int[][] b= {{1,2,3},{4,5},{6,7,8,9}}; 
		
		for(int[] temp:b) {
			for(int e:temp) {
				System.out.print(e+"\t");
			}
			System.out.println();
		}
		
	}

}
