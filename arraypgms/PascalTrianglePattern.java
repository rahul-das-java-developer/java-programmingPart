package com.jsp.arraypgms;

public class PascalTrianglePattern {

	public static void main(String[] args) {
		
		int n=5;
		int sp=n-1;
		
		int[][]	a=pascal(n);
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<sp;j++) 
			{
				System.out.print(" ");
			}
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
			sp--;
		}

	}
	static int[][]	pascal(int size){
		int[][]	a=new int[size][];
		for(int i=0;i<a.length;i++)
		{
			a[i]=new int[i+1];
			for(int j=0;j<a[i].length;j++)
			{
				if(j==0 || i==j)
				{
					a[i][j]=1;
					
				}
				else {
					a[i][j]=a[i-1][j-1]+a[i-1][j];
				}
			}
		}
		return a;
	}

}
