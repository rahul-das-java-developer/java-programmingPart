package com.jsp.arraypgms;

import java.util.Arrays;

public class EvenOddSeperatelyArray {

	public static void main(String[] args) {
		int[]a= {6,10,3,4,7,9,1,12,5};
		Arrays.sort(a);
		String even="";
		String odd="";
		
		for(int i=0; i<a.length;i++)
		{
			if(a[i]%2==0) 
			{
				even+=a[i];
//				if(i!=a.length-1)
					even+=" ";
			}
			else
			{
				odd+=a[i];
				if(i!=a.length-1)
					odd+=" ";
			}
		}
		System.out.println(even+odd);
		

	}

}
