package com.jsp.arraypgms;

public class MatrixMultiplication {

	public static void main(String[] args) {
		int[][] a= {{2,1,2},{1,1,2},{3,2,1}};
		int[][] b= {{1,1,2},{1,3,2},{3,1,1}};
		
		int[][]	c=mulMatrix(a,b);
		for(int[] temp:c)
		{
			for(int e:temp)
			{
				System.out.print(e+"\t");
			}
			System.out.println();
		}

	}
	
	static int[][]	mulMatrix(int[][] a,int[][] b){
		int len=a.length;
		int[][]	c=new int[len][len];
		
		for(int i=0;i<len;i++)
		{
			for(int j=0;j<len;j++) {
				for(int k=0;k<len;k++) {
					c[i][j]+=a[i][k]*b[k][j];
				}
				
			}
		}
		return c;
	}

}
