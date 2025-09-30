package com.jsp.arraypgms;

public class SumDiagonalAntiDiagonalEle {

	public static void main(String[] args) {
		
		int[][] a= {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
		
		int sum=0;
		int len=a.length;
		
//		for(int i=0;i<a.length;i++)
//		{
//			sum+=a[i][i];
//			if(len%2!=0 && i==len/2)
//				continue;
//		sum+=a[i][len-1-i];
//		}
//		System.out.println(sum);
		
		for(int i=0;i<len;i++)
		{
			for(int j=0;j<len;j++)
			{
				if(i==j || i+j==len-1)
				{
					sum+=a[i][j];
				}
			}
		}
		System.out.println(sum);
	}

}
